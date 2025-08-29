package kr.re.kice.adnp.ad.am.base.domain.asi.vo;

import java.sql.Timestamp;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 시험지 검토 의뢰 사용자 정보 VO
 */
@Schema(description = "시험지 검토 의뢰 사용자")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TsppRvwRqstUserVo {

	@Schema(description = "사용자 ID", example = "1001", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "userSn은 필수입니다.")
	private Integer userSn;

	@Schema(description = "시험지 검토 의뢰 ID", example = "2002", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "tsppRvwRqstSn은 필수입니다.")
	private Integer tsppRvwRqstSn;

	@Schema(description = "검토 기준 여부", example = "Y", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 1, message = "tsppRvwCrtrYn은 1자입니다.")
	private String tsppRvwCrtrYn;

	@Schema(description = "최초 등록 일시", example = "2025-07-27T19:45:00", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "frstRegDt은 필수입니다.")
	private Timestamp frstRegDt;

	@Schema(description = "최종 등록 일시", example = "2025-07-27T19:45:00", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "lastRegDt은 필수입니다.")
	private Timestamp lastRegDt;

	@Schema(description = "최초 등록자 아이디", example = "SYSTEM", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "frstRgtrId은 필수입니다.")
	@Size(max = 20, message = "frstRgtrId은 최대 20자입니다.")
	private String frstRgtrId;

	@Schema(description = "최종 등록자 아이디", example = "SYSTEM", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "lastRgtrId은 필수입니다.")
	@Size(max = 20, message = "lastRgtrId은 최대 20자입니다.")
	private String lastRgtrId;

}
