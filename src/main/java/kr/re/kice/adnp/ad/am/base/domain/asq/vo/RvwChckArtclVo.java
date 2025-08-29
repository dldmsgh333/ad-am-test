// RvwChckArtclVo.java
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
 * 점검 검토 항목 정보 VO
 */
@Schema(description = "점검 검토 항목 정보")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RvwChckArtclVo {

	@Schema(description = "점검_검토_항목_ID", example = "ARTCL001", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "rvwChckArtclId는 필수입니다.")
	@Size(max = 20, message = "rvwChckArtclId는 최대 20자입니다.")
	private String rvwChckArtclId;

	@Schema(description = "버전", example = "1", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "verCnt는 필수입니다.")
	private Integer verCnt;

	@Schema(description = "항목_상위", example = "PARENT001", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 100, message = "artclUp는 최대 100자입니다.")
	private String artclUp;

	@Schema(description = "항목_내용", example = "검토할 항목 설명", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 4000, message = "artclCn는 최대 4000자입니다.")
	private String artclCn;

	@Schema(description = "등록_사용자_ID", example = "100", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer regUserSn;

	@Schema(description = "등록_일시", example = "20250727163000", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 14, message = "regDt는 최대 14자입니다.")
	private String regDt;

	@Schema(description = "수정_사용자_ID", example = "101", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer mdfcnUserSn;

	@Schema(description = "수정_일시", example = "20250727164500", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 14, message = "mdfcnDt는 최대 14자입니다.")
	private String mdfcnDt;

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
