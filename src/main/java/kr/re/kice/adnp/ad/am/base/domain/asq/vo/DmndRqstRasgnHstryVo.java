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
 * 요청 의뢰 재배정 이력 정보 VO
 */
@Schema(description = "요청 의뢰 재배정 이력 정보")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DmndRqstRasgnHstryVo {

	@Schema(description = "요청_의뢰_재배정_이력_ID", example = "1", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "dmndRqstRasgnHstry는 필수입니다.")
	private Integer dmndRqstRasgnHstry;

	@Schema(description = "상위_요청_의뢰_ID", example = "1", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer upDmndRqstSn;

	@Schema(description = "요청_의뢰_ID", example = "1", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer dmndRqstSn;

	@Schema(description = "이전_요청_의뢰_사용자_ID", example = "1", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer bfrDmndRqstUserSn;

	@Schema(description = "등록_사용자_ID", example = "1", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer regUserSn;

	@Schema(description = "등록_일시", example = "20250727163000", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "regDt는 필수입니다.")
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
