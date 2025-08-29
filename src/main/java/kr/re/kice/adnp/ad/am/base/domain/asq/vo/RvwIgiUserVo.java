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
 * 검토 검수 사용자 정보 VO
 */
@Schema(description = "검토 검수 사용자 정보")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RvwIgiUserVo {

	@Schema(description = "요청_계획_ID", example = "100", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "dmndPlanSn은 필수입니다.")
	private Integer dmndPlanSn;

	@Schema(description = "검토의뢰_ID", example = "200", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "rvwRqstSn은 필수입니다.")
	private Integer rvwRqstSn;

	@Schema(description = "검토차수", example = "1", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "rvwCycl은 필수입니다.")
	private Integer rvwCycl;

	@Schema(description = "자료_ID", example = "300", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "dataSn은 필수입니다.")
	private Integer dataSn;

	@Schema(description = "과목_ID", example = "400", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "sbjctSn은 필수입니다.")
	private Integer sbjctSn;

	@Schema(description = "승인자_ID", example = "500", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "aprvUserSn은 필수입니다.")
	private Integer aprvUserSn;

	@Schema(description = "검토상태_코드", example = "COMPLETED", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "rvwSttsCd는 필수입니다.")
	@Size(max = 50, message = "rvwSttsCd는 최대 50자입니다.")
	private String rvwSttsCd;

	@Schema(description = "삭제여부", example = "N", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "delYn는 필수입니다.")
	@Size(max = 1, message = "delYn는 최대 1자입니다.")
	private String delYn;

	@Schema(description = "등록_일시", example = "20250727163000", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 14, message = "regDt는 최대 14자입니다.")
	private String regDt;

	@Schema(description = "등록_사용자_ID", example = "600", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer regUserSn;

	@Schema(description = "수정_일시", example = "20250727164500", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 14, message = "mdfcnDt는 최대 14자입니다.")
	private String mdfcnDt;

	@Schema(description = "수정_사용자_ID", example = "601", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer mdfcnUserSn;

	@Schema(description = "사용자_검수차수", example = "2", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 20, message = "userIgiCycl는 최대 20자입니다.")
	private String userIgiCycl;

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
