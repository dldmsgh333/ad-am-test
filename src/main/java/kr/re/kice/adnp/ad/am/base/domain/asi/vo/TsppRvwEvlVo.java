// TsppRvwEvlVo.java
package kr.re.kice.adnp.ad.am.base.domain.asi.vo;

import java.sql.Timestamp;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 시험지 검토 평가 VO
 */
@Schema(description = "시험지 검토 평가")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TsppRvwEvlVo {

	@Schema(description = "시험지_검토_상태_ID", example = "1", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "tsppRvwSttsSn은 필수입니다.")
	private Integer tsppRvwSttsSn;

	@Schema(description = "검토_코드", example = "100", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "rvwCd은 필수입니다.")
	private Integer rvwCd;

	@Schema(description = "검토_결과", example = "Y", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 1, message = "rvwRsltYn는 최대 1자입니다.")
	private String rvwRsltYn;

	@Schema(description = "최초등록일시", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "frstRegDt는 필수입니다.")
	private Timestamp frstRegDt;

	@Schema(description = "최종등록일시", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "lastRegDt는 필수입니다.")
	private Timestamp lastRegDt;

	@Schema(description = "최초등록자아이디", example = "SYSTEM", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "frstRgtrId는 필수입니다.")
	@Size(max = 20, message = "frstRgtrId는 최대 20자입니다.")
	private String frstRgtrId;

	@Schema(description = "최종등록자아이디", example = "SYSTEM", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "lastRgtrId는 필수입니다.")
	@Size(max = 20, message = "lastRgtrId는 최대 20자입니다.")
	private String lastRgtrId;

}
