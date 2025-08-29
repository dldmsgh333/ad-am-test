// PageableApi.java
package kr.re.kice.adnp.ad.am.base.swagger;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 공통 페이징 Swagger 파라미터 정의용 어노테이션
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Parameters(
	{
		@Parameter(
			name = "pageinfoIsPaging",
			in = ParameterIn.QUERY,
			description = "페이징 여부",
			schema = @Schema(type = "boolean", defaultValue = "true")
		),
		@Parameter(
			name = "pagePage",
			in = ParameterIn.QUERY,
			description = "페이지 번호",
			schema = @Schema(type = "integer", defaultValue = "1")
		),
		@Parameter(
			name = "pageRows",
			in = ParameterIn.QUERY,
			description = "페이지당 결과 수",
			schema = @Schema(type = "integer", defaultValue = "10")
		),
		@Parameter(
			name = "pageSidx",
			in = ParameterIn.QUERY,
			description = "정렬 기준 컬럼명",
			schema = @Schema(type = "string", example = "createdDate")
		)
	}
)
public @interface PageableApi {
}
