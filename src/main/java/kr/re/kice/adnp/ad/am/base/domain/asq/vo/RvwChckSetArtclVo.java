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
 * 검토 점검 세트 항목 정보 VO
 */
@Schema(description = "검토 점검 세트 항목 정보")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RvwChckSetArtclVo {

	@Schema(description = "검토_점검_세트_ID", example = "SET001", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "rvwChckSetId는 필수입니다.")
	@Size(max = 20, message = "rvwChckSetId는 최대 20자입니다.")
	private String rvwChckSetId;

	@Schema(description = "순서", example = "1", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "seq는 필수입니다.")
	private Integer seq;

	@Schema(description = "검토_검토_항목_ID", example = "ART001", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 20, message = "rvwChckArtclId는 최대 20자입니다.")
	private String rvwChckArtclId;

	@Schema(description = "버전", example = "1", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer verCnt;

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
