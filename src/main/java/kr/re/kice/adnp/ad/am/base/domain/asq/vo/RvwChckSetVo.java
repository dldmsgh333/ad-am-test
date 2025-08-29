// RvwChckSetVo.java
package kr.re.kice.adnp.ad.am.base.domain.asq.vo;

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
 * 검토 점검 세트 정보 VO
 */
@Schema(description = "검토 점검 세트 정보")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RvwChckSetVo {

	@Schema(description = "검토_점검_세트_ID", example = "SET001", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "rvwChckSetId는 필수입니다.")
	@Size(max = 20, message = "rvwChckSetId는 최대 20자입니다.")
	private String rvwChckSetId;

	@Schema(description = "요청_계획_ID", example = "100", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer dmndPlanSn;

	@Schema(description = "점검_세트_구분", example = "TYPE_A", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 50, message = "chckSetSeCd는 최대 50자입니다.")
	private String chckSetSeCd;

	@Schema(description = "설명", example = "기본 점검 세트", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 100, message = "expln는 최대 100자입니다.")
	private String expln;

	@Schema(description = "등록_일시", example = "20250727163000", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 14, message = "regDt는 최대 14자입니다.")
	private String regDt;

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
