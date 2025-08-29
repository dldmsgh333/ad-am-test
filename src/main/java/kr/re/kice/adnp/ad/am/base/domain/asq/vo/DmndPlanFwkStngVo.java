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

@Schema(description = "요청계획 기능 설정 상세")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DmndPlanFwkStngVo implements Serializable {

	private static final long serialVersionUID = 1L;

	@Schema(description = "요청계획아이디", example = "DMP20250825001", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "요청계획아이디는 필수입니다.")
	@Size(max = 20, message = "최대 20자")
	private String dmndPlanId;

	@Schema(description = "사용자그룹코드", example = "UG001", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "사용자그룹코드는 필수입니다.")
	@Size(max = 20, message = "최대 20자")
	private String userGroupId;

	@Schema(description = "기능코드", example = "10101", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@NotBlank(message = "기능코드는 필수입니다.")
	@Size(max = 5, message = "최대 5자")
	private String fwkCd;

	@Schema(description = "최초등록자아이디", example = "SYSTEM", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "최초등록자아이디는 필수입니다.")
	@Size(max = 20, message = "최대 20자")
	private String frstRgtrId;

	@Schema(description = "최초등록일시", example = "2025-08-25 10:30:00", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	private Timestamp frstRegDt;

	@Schema(description = "최종등록자아이디", example = "SYSTEM", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "최종등록자아이디는 필수입니다.")
	@Size(max = 20, message = "최대 20자")
	private String lastRgtrId;

	@Schema(description = "최종등록일시", example = "2025-08-25 10:30:00", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	private Timestamp lastRegDt;
}
