// DmndPlanSlctnMbcmtVo.java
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
 * 요청 계획 선정 위원 정보 VO
 */
@Schema(description = "요청 계획 선정 위원")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DmndPlanSlctnMbcmtVo {

	@Schema(description = "요청 계획 선정 위원 ID", example = "1", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "dmndPlanSlctnMbcmtD는 필수입니다.")
	private Integer dmndPlanSlctnMbcmtD;

	@Schema(description = "사용자 ID", example = "1", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "userSn는 필수입니다.")
	private Integer userSn;

	@Schema(description = "사용자 팀 ID", example = "2", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer userTeamSn;

	@Schema(description = "요청 계획 ID", example = "1", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "dmndPlanSn는 필수입니다.")
	private Integer dmndPlanSn;

	@Schema(description = "등록 사용자 ID", example = "1", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer regUserSn;

	@Schema(description = "등록 일시 (YYYYMMDDHH24MISS)", example = "20240101123045",
		nullable = true, requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 14, message = "regDt는 최대 14자입니다.")
	private String regDt;

	@Schema(description = "최초 등록 일시", example = "2024-01-01T12:30:45", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "frstRegDt는 필수입니다.")
	private Timestamp frstRegDt;

	@Schema(description = "최종 등록 일시", example = "2024-01-02T13:45:30", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "lastRegDt는 필수입니다.")
	private Timestamp lastRegDt;

	@Schema(description = "최초 등록자 아이디", example = "SYSTEM", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "frstRgtrId는 비어 있을 수 없습니다.")
	@Size(max = 20, message = "frstRgtrId는 최대 20자입니다.")
	private String frstRgtrId;

	@Schema(description = "최종 등록자 아이디", example = "SYSTEM", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "lastRgtrId는 비어 있을 수 없습니다.")
	@Size(max = 20, message = "lastRgtrId는 최대 20자입니다.")
	private String lastRgtrId;

}
