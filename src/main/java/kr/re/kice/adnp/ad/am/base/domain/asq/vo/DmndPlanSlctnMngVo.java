// DmndPlanSlctnMngVo.java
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
 * 요청 계획 선정 관리 VO
 */
@Schema(description = "요청 계획 선정 관리")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DmndPlanSlctnMngVo {

	@Schema(description = "요청 계획 위원 선정 ID", example = "1", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "dmndPlanSlctnMbcmtId는 필수입니다.")
	private Integer dmndPlanSlctnMbcmtId;

	@Schema(description = "위원 선정 구분", example = "A1", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 50, message = "최대 50자")
	private String mbcmtSlctnSeCd;

	@Schema(description = "요청 계획 ID", example = "10", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer dmndPlanSn;

	@Schema(description = "사용자 ID", example = "100", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer userSn;

	@Schema(description = "위원 확정 여부(Y/N)", example = "Y", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 1, message = "Y 또는 N")
	private String mbcmtCfmtnYn;

	@Schema(description = "의뢰 확정 여부(Y/N)", example = "N", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 1, message = "Y 또는 N")
	private String rqstCfmtnYn;

	@Schema(description = "의뢰 확정 일시(YYYYMMDDHH24MISS)", example = "20250728153045",
		nullable = true, requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 14, message = "YYYYMMDDHH24MISS 포맷으로 14자")
	private String rqstCfmtnDt;

	@Schema(description = "위원 확정 일시(YYYYMMDDHH24MISS)", example = "20250728153100",
		nullable = true, requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 14, message = "YYYYMMDDHH24MISS 포맷으로 14자")
	private String mbcmtCfmtnDt;

	@Schema(description = "과목 ID", example = "5", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer sbjctSn;

	@Schema(description = "요청 계획 사용자 ID", example = "200", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer dmndPlanUserSn;

	@Schema(description = "최초등록일시", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "frstRegDt는 필수입니다.")
	private Timestamp frstRegDt;

	@Schema(description = "최종등록일시", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "lastRegDt는 필수입니다.")
	private Timestamp lastRegDt;

	@Schema(description = "최초등록자아이디", example = "system", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "frstRgtrId는 필수입니다.")
	@Size(max = 20, message = "최대 20자")
	private String frstRgtrId;

	@Schema(description = "최종등록자아이디", example = "system", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "lastRgtrId는 필수입니다.")
	@Size(max = 20, message = "최대 20자")
	private String lastRgtrId;

}
