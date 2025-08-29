package kr.re.kice.adnp.ad.am.base.domain.asq.vo;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 학력진단출제출제_요청계획_교과목_상세 VO
 */
@Schema(description = "요청계획 교과목 상세")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DmndPlanCoursVo implements Serializable {

	private static final long serialVersionUID = 1L;

	@Schema(description = "요청계획아이디", example = "DMP20250825001", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "요청계획아이디는 필수입니다.")
	@Size(max = 20, message = "최대 20자까지 입력 가능합니다.")
	private String dmndPlanId;

	@Schema(description = "학교급코드", example = "0000000001", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@NotBlank(message = "학교급코드는 필수입니다.")
	@Size(max = 10, message = "최대 10자까지 입력 가능합니다.")
	private String scclSeCd;

	@Schema(description = "학년구분코드", example = "1", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "학년구분코드는 필수입니다.")
	@Size(max = 1, message = "최대 1자까지 입력 가능합니다.")
	private String scyrSeCd;

	@Schema(description = "교과목구분코드", example = "01", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "교과목구분코드는 필수입니다.")
	@Size(max = 2, message = "최대 2자까지 입력 가능합니다.")
	private String coursSeCd;

	@Schema(description = "최초등록자아이디", example = "SYSTEM", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "최초등록자아이디는 필수입니다.")
	@Size(max = 20, message = "최대 20자까지 입력 가능합니다.")
	private String frstRgtrId;

	@Schema(description = "최초등록일시", example = "20250825103000", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	private Timestamp frstRegDt;

	@Schema(description = "최종등록자아이디", example = "SYSTEM", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "최종등록자아이디는 필수입니다.")
	@Size(max = 20, message = "최대 20자까지 입력 가능합니다.")
	private String lastRgtrId;

	@Schema(description = "최종등록일시", example = "20250825103000", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	private Timestamp lastRegDt;
}
