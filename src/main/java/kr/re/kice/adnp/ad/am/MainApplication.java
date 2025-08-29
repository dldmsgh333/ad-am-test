package kr.re.kice.adnp.ad.am;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import kr.re.kice.adnp.cm.lib.annotation.CommonAdnpApplication;
import kr.re.kice.adnp.cm.lib.config.security.SecurityConfig;
import lombok.extern.slf4j.Slf4j;

/**
 * API Main Application
 *
 * <p>상세 설명: API Application의 Main Class 를 정의
 *
 * <pre>
 * ==================================================================
 *  수정일       수정자        수정내용
 * ==================================================================
 *  2025.06.11.  신덕진        최초 생성
 * ==================================================================
 * </pre>
 *
 * @author 응용공통 신덕진
 * @version 1.0
 * @since 2025.06.11
 */
@Slf4j
@CommonAdnpApplication
@SpringBootApplication(scanBasePackages = "kr.re.kice.adnp.ad.am", exclude = {SecurityConfig.class})
public class MainApplication {

	public static void main(String[] args) {
		SpringApplication.run(MainApplication.class, args);
	}
}
