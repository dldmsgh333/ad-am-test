// QitemChckSetVo.java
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
 * 문항 점검 세트 정보 VO
 */
@Schema(description = "문항 점검 세트 정보")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QitemChckSetVo {

	@Schema(description = "문항_검토_이력_ID", example = "1", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "qitemRvwHstrySn은 필수입니다.")
	private Integer qitemRvwHstrySn;

	@Schema(description = "검토_점검_세트_ID", example = "SET001", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "rvwChckSetId은 비어 있을 수 없습니다.")
	@Size(max = 20, message = "rvwChckSetId는 최대 20자입니다.")
	private String rvwChckSetId;

	@Schema(description = "순서", example = "1", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "seq는 필수입니다.")
	private Integer seq;

	@Schema(description = "승인_여부", example = "Y", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 1, message = "aprvYn는 최대 1자입니다.")
	private String aprvYn;

	@Schema(description = "점검_의견", example = "검토 의견", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 4000, message = "chckOpnnCn는 최대 4000자입니다.")
	private String chckOpnnCn;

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
	@NotBlank(message = "frstRgtrId는 비어 있을 수 없습니다.")
	@Size(max = 20, message = "frstRgtrId는 최대 20자입니다.")
	private String frstRgtrId;

	@Schema(description = "최종등록자아이디", example = "SYSTEM", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "lastRgtrId는 비어 있을 수 없습니다.")
	@Size(max = 20, message = "lastRgtrId는 최대 20자입니다.")
	private String lastRgtrId;

}
