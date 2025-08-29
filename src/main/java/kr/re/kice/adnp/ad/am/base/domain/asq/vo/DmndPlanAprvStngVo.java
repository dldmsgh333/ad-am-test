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

@Schema(description = "요청계획 승인설정 기본")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DmndPlanAprvStngVo implements Serializable {

	private static final long serialVersionUID = 1L;

	@Schema(description = "요청계획아이디", example = "20250826DMP000000101", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "요청계획아이디는 필수입니다.")
	@Size(max = 20, message = "최대 20자")
	private String dmndPlanId;

	@Schema(description = "사용자그룹코드", example = "20250826CCC000000001", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "사용자그룹코드는 필수입니다.")
	@Size(max = 20, message = "최대 20자")
	private String userGroupId;

	@Schema(description = "파일업로드여부(Y/N)", example = "N", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 1, message = "최대 1자")
	private String fileUldYn;

	@Schema(description = "점검세트여부(Y/N)", example = "N", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 1, message = "최대 1자")
	private String chckSetYn;

	@Schema(description = "검토점검세트아이디", example = "20250827RCS000000001", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 20, message = "최대 20자")
	private String rvwChckSetId;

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
