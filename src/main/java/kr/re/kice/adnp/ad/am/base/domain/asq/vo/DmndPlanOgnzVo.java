package kr.re.kice.adnp.ad.am.base.domain.asq.vo;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "요청계획 조직 상세")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DmndPlanOgnzVo implements Serializable {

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

	@Schema(description = "조직번호", example = "100", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "조직번호는 필수입니다.")
	private Long orgzNo;

	@Schema(description = "상위조직번호", example = "0", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "상위조직번호는 필수입니다.")
	private Long upOrgzNo;

	@Schema(description = "조직단계", example = "1", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "조직단계는 필수입니다.")
	private Long orgzStp;

	@Schema(description = "조직단계순서", example = "1", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "조직단계순서는 필수입니다.")
	private Long orgzStpSeq;

	@Schema(description = "조직명", example = "국어과", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "조직명은 필수입니다.")
	@Size(max = 100, message = "최대 100자")
	private String orgzNm;

	@Schema(description = "승인대상여부(Y/N)", example = "Y", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 1, message = "최대 1자")
	private String aprvTrgtYn;

	@Schema(description = "최초등록자아이디", example = "SYSTEM", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "최초등록자아이디는 필수입니다.")
	@Size(max = 20, message = "최대 20자")
	private String frstRgtrId;

	@Schema(description = "최초등록일시", example = "2025-08-26 10:00:00", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	private Timestamp frstRegDt;

	@Schema(description = "최종등록자아이디", example = "SYSTEM", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "최종등록자아이디는 필수입니다.")
	@Size(max = 20, message = "최대 20자")
	private String lastRgtrId;

	@Schema(description = "최종등록일시", example = "2025-08-26 10:00:00", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	private Timestamp lastRegDt;
}
