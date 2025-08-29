package kr.re.kice.adnp.ad.am.config.security;

import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "security")
public class SecurityProperties {
	/** application.yml 의 security.public-uris 항목이 여기에 바인딩됩니다. */
	private List<String> publicUris = new ArrayList<>();

	public List<String> getPublicUris() {
		return publicUris;
	}

	public void setPublicUris(List<String> publicUris) {
		this.publicUris = publicUris;
	}
}
