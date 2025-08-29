// TsppDmndPlanVo.java
package kr.re.kice.adnp.ad.am.base.domain.asi.vo;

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
 * 시험지 요청 계획 정보 VO
 */
@Schema(description = "시험지 요청 계획 정보")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TsppDmndPlanVo {

	@Schema(description = "시험지_요청_계획_ID", example = "1", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "tsppDmndPlanSn은 필수입니다.")
	private Integer tsppDmndPlanSn;

	@Schema(description = "계획_이름", example = "중간고사_계획", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 50, message = "planTtl는 최대 50자입니다.")
	private String planTtl;

	@Schema(description = "시작_일시", example = "20250701080000", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 14, message = "bgnnDt는 최대 14자입니다.")
	private String bgnnDt;

	@Schema(description = "종료_일시", example = "20250701230000", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 14, message = "endDt는 최대 14자입니다.")
	private String endDt;

	@Schema(description = "계획_상태_코드", example = "PLANNED", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 50, message = "planSttsCd는 최대 50자입니다.")
	private String planSttsCd;

	@Schema(description = "삭제_여부", example = "N", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 1, message = "delYn는 최대 1자입니다.")
	private String delYn;

	@Schema(description = "등록_사용자_ID", example = "100", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer regUserSn;

	@Schema(description = "등록_일시", example = "20250727120000", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "regDt는 필수입니다.")
	@Size(max = 14, message = "regDt는 최대 14자입니다.")
	private String regDt;

	@Schema(description = "수정_사용자_ID", example = "101", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer mdfcnUserSn;

	@Schema(description = "수정_일시", example = "20250727121500", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 14, message = "mdfcnDt는 최대 14자입니다.")
	private String mdfcnDt;

	@Schema(description = "시행_구분", example = "AUTO", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 50, message = "enfcSeCd는 최대 50자입니다.")
	private String enfcSeCd;

	@Schema(description = "시행_상세_구분", example = "DETAIL", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 50, message = "enfcDtlSeCd는 최대 50자입니다.")
	private String enfcDtlSeCd;

	@Schema(description = "비고", example = "추가 검토 필요", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private String rmrkCn;

	@Schema(description = "노출_여부", example = "Y", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 1, message = "exprsYn는 최대 1자입니다.")
	private String exprsYn;

	@Schema(description = "승인_그룹_번호", example = "3", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Long aprvGroupNo;

	@Schema(description = "승인_여부", example = "Y", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 1, message = "aprvYn는 최대 1자입니다.")
	private String aprvYn;

	@Schema(description = "출제_계획_ID", example = "2", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer otptPlanSn;

	@Schema(description = "검토_계획_ID", example = "4", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer rvwPlanSn;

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
