// RvwCrtrComVo.java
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
 * 검토 기준 공통 정보 VO
 */
@Schema(description = "검토 기준 공통 정보")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RvwCrtrComVo {

	@Schema(description = "검토_기준_공통_ID", example = "1", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "rvwCrtrComSn은 필수입니다.")
	private Integer rvwCrtrComSn;

	@Schema(description = "영역_코드", example = "AREA01", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 50, message = "rlmCd는 최대 50자입니다.")
	private String rlmCd;

	@Schema(description = "문항_개수", example = "10", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer qitemCnt;

	@Schema(description = "검토_기준_ID", example = "5", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer rvwCrtrSn;

	@Schema(description = "평가_영역_코드", example = "EVAL01", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 50, message = "evlRlmCd는 최대 50자입니다.")
	private String evlRlmCd;

	@Schema(description = "하위_여부", example = "Y", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 1, message = "lwrYn는 최대 1자입니다.")
	private String lwrYn;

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
