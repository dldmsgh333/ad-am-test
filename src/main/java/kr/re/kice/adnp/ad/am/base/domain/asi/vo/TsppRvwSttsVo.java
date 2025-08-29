// TsppRvwSttsVo.java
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
 * 시험지 검토 상태 정보 VO
 */
@Schema(description = "시험지 검토 상태")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TsppRvwSttsVo {

	@Schema(description = "시험지 검토 상태 ID", example = "1", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "tsppRvwSttsSn은 필수입니다.")
	private Integer tsppRvwSttsSn;

	@Schema(description = "검토 차수", example = "1", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer rvwCycl;

	@Schema(description = "사용자 ID", example = "1001", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer userSn;

	@Schema(description = "검토 상태 코드", example = "COMPLETE", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 50, message = "rvwSttsCd은 최대 50자입니다.")
	private String rvwSttsCd;

	@Schema(description = "검토 의견", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private String rvwOpnnCn;

	@Schema(description = "시험지 요청 의뢰 ID", example = "2002", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer tsppDmndRqstSn;

	@Schema(description = "시험지 ID", example = "3003", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer tsppSn;

	@Schema(description = "등록 사용자 ID", example = "1001", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer regUserSn;

	@Schema(description = "등록 일시", example = "20250727195000", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "regDt은 필수입니다.")
	@Size(max = 14, message = "regDt은 14자입니다.")
	private String regDt;

	@Schema(description = "수정 사용자 ID", example = "1002", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer mdfcnUserSn;

	@Schema(description = "수정 일시", example = "20250727195100", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 14, message = "mdfcnDt은 14자입니다.")
	private String mdfcnDt;

	@Schema(description = "의견 내용", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private String opnnCn;

	@Schema(description = "최초 등록 일시", example = "2025-07-27T19:52:00", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "frstRegDt은 필수입니다.")
	private Timestamp frstRegDt;

	@Schema(description = "최종 등록 일시", example = "2025-07-27T19:52:00", nullable = false,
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
