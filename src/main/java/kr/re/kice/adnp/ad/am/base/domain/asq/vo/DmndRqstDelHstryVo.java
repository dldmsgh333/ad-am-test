package kr.re.kice.adnp.ad.am.base.domain.asq.vo;

import java.sql.Timestamp;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 요청·의뢰 삭제 이력 VO
 */
@Schema(description = "요청·의뢰 삭제 이력")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DmndRqstDelHstryVo {

	@Schema(description = "요청 의뢰 ID", example = "1", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "dmndRqstSn은 필수입니다.")
	private Integer dmndRqstSn;

	@Schema(description = "자료 ID", example = "10", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "dataSn은 필수입니다.")
	private Integer dataSn;

	@Schema(description = "순서", example = "1", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "seq는 필수입니다.")
	private Integer seq;

	@Schema(description = "등록 사용자 ID", example = "100", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer regUserSn;

	@Schema(description = "등록 일시 (yyyyMMddHHmmss)", example = "20250727161000",
		nullable = false, requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "regDt은 필수입니다.")
	@Size(max = 14, message = "14자리여야 합니다.")
	private String regDt;

	@Schema(description = "삭제 이력 ID", example = "5", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "dmndRqstDelHstrySn은 필수입니다.")
	private Integer dmndRqstDelHstrySn;

	@Schema(description = "상위 요청 의뢰 ID", example = "1", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer upDmndRqstSn;

	@Schema(description = "최초등록일시", example = "2025-07-27T16:10:00", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "frstRegDt은 필수입니다.")
	private Timestamp frstRegDt;

	@Schema(description = "최종등록일시", example = "2025-07-27T16:10:00", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "lastRegDt은 필수입니다.")
	private Timestamp lastRegDt;

	@Schema(description = "최초등록자아이디", example = "admin", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "frstRgtrId은 필수입니다.")
	@Size(max = 20, message = "최대 20자입니다.")
	private String frstRgtrId;

	@Schema(description = "최종등록자아이디", example = "admin", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "lastRgtrId은 필수입니다.")
	@Size(max = 20, message = "최대 20자입니다.")
	private String lastRgtrId;

}
