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
 * 요청 계획 사용자 자료 이력 VO
 */
@Schema(description = "요청 계획 사용자 자료 이력")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DmndPlanUserDataHstryVo {

	@Schema(description = "요청 의뢰 ID", example = "1", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "dmndRgstSn은 필수입니다.")
	private Integer dmndRgstSn;

	@Schema(description = "자료 ID", example = "1", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "dataSn은 필수입니다.")
	private Integer dataSn;

	@Schema(description = "상태 코드", example = "READY", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "sttsCd는 비어 있을 수 없습니다.")
	@Size(max = 50, message = "최대 50자")
	private String sttsCd;

	@Schema(description = "등록 사용자 ID", example = "100", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer regUserSn;

	@Schema(description = "등록 일시(YYYYMMDDHH24MISS)", example = "20250728160000",
		nullable = false, requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "regDt는 필수입니다.")
	@Size(max = 14, message = "YYYYMMDDHH24MISS 포맷으로 14자")
	private String regDt;

	@Schema(description = "수정 사용자 ID", example = "101", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer mdfcnUserSn;

	@Schema(description = "수정 일시(YYYYMMDDHH24MISS)", example = "20250728161000",
		nullable = true, requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 14, message = "YYYYMMDDHH24MISS 포맷으로 14자")
	private String mdfcnDt;

	@Schema(description = "사용자 검수 차수", example = "CYCLE1", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 20, message = "최대 20자")
	private String userIgiCycl;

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
