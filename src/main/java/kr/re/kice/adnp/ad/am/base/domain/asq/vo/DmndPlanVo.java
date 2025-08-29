package kr.re.kice.adnp.ad.am.base.domain.asq.vo;

import java.sql.Timestamp;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 요청 계획 기본 VO (DDL: asq_dmnd_plan_b)
 */
@Schema(description = "요청 계획 정보")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DmndPlanVo {

	@Schema(description = "요청 계획 ID", example = "PLAN20250001", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "dmndPlanId는 필수입니다.")
	@Size(max = 20)
	private String dmndPlanId;

	@Schema(description = "계획 이름", example = "국어과 평가 계획", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank
	@Size(max = 200)
	private String planTtl;

	@Schema(description = "계획 구분 코드", example = "A001", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank
	@Size(max = 10)
	private String planSeCd;

	@Schema(description = "시작 일시(yyyyMMddHHmmss)", example = "20250101090000",
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank
	@Size(min = 14, max = 14)
	private String bgngDt;

	@Schema(description = "종료 일시(yyyyMMddHHmmss)", example = "20250131180000",
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank
	@Size(min = 14, max = 14)
	private String endDt;

	@Schema(description = "상위 요청 계획 일련번호", example = "2")
	@Size(max = 20)
	private String upDmndPlanId;

	@Schema(description = "분류체계 버전 일련번호", example = "3")
	@Size(max = 20)
	private String clsfSystmVerId;

	@Schema(description = "계획 상태 코드", example = "STT01", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank
	@Size(max = 10)
	private String planSttsCd;

	@Schema(description = "삭제 여부 (Y/N)", example = "N")
	@Size(max = 1)
	private String delYn;

	@Schema(description = "시험 구분 코드", example = "EXM01")
	@Size(max = 2)
	private String enfcSeCd;

	@Schema(description = "시험 상세 구분 코드", example = "EXM001")
	@Size(max = 2)
	private String enfcDtlSeCd;

	@Schema(description = "위원 유형 코드", example = "A01")
	@Size(max = 4)
	private String mbcmtTypeCd;

	@Schema(description = "비고", example = "비고 내용")
	@Size(max = 500)
	private String rmrkCn;

	@Schema(description = "노출 여부 (Y/N)", example = "Y")
	@Size(max = 1)
	private String expsrYn;

	@Schema(description = "문항관리 노출 여부 (Y/N)", example = "Y")
	@Size(max = 1)
	private String qitemMngExpsrYn;

	@Schema(description = "승인 그룹 번호", example = "101")
	private Long aprvGroupNo;

	@Schema(description = "승인 여부 (Y/N)", example = "Y")
	@Size(max = 1)
	private String aprvYn;

	@Schema(description = "최초 등록 일시")
	private Timestamp frstRegDt;

	@Schema(description = "최종 등록 일시")
	private Timestamp lastRegDt;

	@Schema(description = "최초 등록자 ID", example = "admin")
	@Size(max = 20)
	private String frstRgtrId;

	@Schema(description = "최종 등록자 ID", example = "admin")
	@Size(max = 20)
	private String lastRgtrId;

}
