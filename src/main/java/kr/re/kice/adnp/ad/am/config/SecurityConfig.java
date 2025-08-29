package kr.re.kice.adnp.ad.am.config;

import java.util.Arrays;
import java.util.stream.Collectors;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.security.web.util.matcher.NegatedRequestMatcher;
import org.springframework.security.web.util.matcher.OrRequestMatcher;
import org.springframework.security.web.util.matcher.RequestMatcher;

import kr.re.kice.adnp.cm.lib.component.PublicPathMatcher;
import kr.re.kice.adnp.cm.lib.config.security.AdnpAuthorizationManager;
import kr.re.kice.adnp.cm.lib.config.security.JwtAuthenticationEntryPoint;
import kr.re.kice.adnp.cm.lib.config.security.JwtAuthenticationFilter;
import kr.re.kice.adnp.cm.lib.config.security.JwtProperties;

@Configuration("myAppSecurityConfig")
@EnableWebSecurity
@EnableConfigurationProperties(JwtProperties.class)
public class SecurityConfig {

	private final JwtAuthenticationFilter jwtAuthenticationFilter;
	private final AdnpAuthorizationManager adnpAuthorizationManager;
	private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;
	private final PublicPathMatcher publicPathMatcher;

	public SecurityConfig(
		JwtAuthenticationFilter jwtAuthenticationFilter,
		AdnpAuthorizationManager adnpAuthorizationManager,
		JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint,
		PublicPathMatcher publicPathMatcher) {
		this.jwtAuthenticationFilter = jwtAuthenticationFilter;
		this.adnpAuthorizationManager = adnpAuthorizationManager;
		this.jwtAuthenticationEntryPoint = jwtAuthenticationEntryPoint;
		this.publicPathMatcher = publicPathMatcher;
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return PasswordEncoderFactories.createDelegatingPasswordEncoder();
	}

	@Bean
	@Order(1)
	public SecurityFilterChain publicFilterChain(HttpSecurity http) throws Exception {
		final String[] publicPaths = publicPathMatcher.getPublicPathPatterns().toArray(new String[0]);

		final RequestMatcher publicMatcher = new OrRequestMatcher(
			Arrays.stream(publicPaths)
				.map(AntPathRequestMatcher::new)
				.collect(Collectors.toList()));

		http
			.requestMatcher(publicMatcher)
			.csrf().disable()
			.sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
			.and()
			.authorizeRequests()
			.anyRequest().permitAll();

		return http.build();
	}

	@Bean
	@Order(2)
	public SecurityFilterChain apiFilterChain(HttpSecurity http) throws Exception {
		final String[] publicPaths = publicPathMatcher.getPublicPathPatterns().toArray(new String[0]);

		final RequestMatcher publicMatcher = new OrRequestMatcher(
			Arrays.stream(publicPaths)
				.map(AntPathRequestMatcher::new)
				.collect(Collectors.toList()));

		http
			.requestMatcher(new NegatedRequestMatcher(publicMatcher))
			.csrf().disable()
			.sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
			.and()
			.exceptionHandling().authenticationEntryPoint(jwtAuthenticationEntryPoint)
			.and()
			.authorizeRequests()
			.anyRequest().permitAll()
			//			.anyRequest().access("@adnpAuthorizationManager.check(authentication, request)")
			.and()
			.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

		return http.build();
	}
}
