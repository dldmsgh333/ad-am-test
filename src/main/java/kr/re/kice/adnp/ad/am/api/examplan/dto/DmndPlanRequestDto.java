package kr.re.kice.adnp.ad.am.api.examplan.dto;

import java.util.List;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "요청계획 Request DTO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DmndPlanRequestDto {
	@Schema(description = "계획제목", example = "2025 시스템테스트", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "계획제목은 필수입니다.")
	@Size(max = 256, message = "계획제목은 최대 256자까지 가능합니다.")
	private String planTtl;

	@Schema(description = "계획구분코드", example = "ALL", nullable = false, requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "계획구분코드는 필수입니다.")
	private String planSeCd;

	@Schema(description = "시작일자", example = "20250826", nullable = false, requiredMode = Schema.RequiredMode.REQUIRED)
	private String bgngDt;

	@Schema(description = "종료일자", example = "20250826", nullable = false, requiredMode = Schema.RequiredMode.REQUIRED)
	private String endDt;

	@Schema(description = "상위요청계획ID", example = "", nullable = true, requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private String upDmndPlanId;

	@Schema(description = "계획상태코드", example = "03", nullable = false, requiredMode = Schema.RequiredMode.REQUIRED)
	private String planSttsCd;

	@Schema(description = "삭제여부", example = "N", nullable = false, requiredMode = Schema.RequiredMode.REQUIRED)
	private String delYn;

	@Schema(description = "시행구분코드", example = "00", nullable = false, requiredMode = Schema.RequiredMode.REQUIRED)
	private String enfcSeCd;

	@Schema(description = "시행상세구분코드", example = "00", nullable = false, requiredMode = Schema.RequiredMode.REQUIRED)
	private String enfcDtlSeCd;

	@Schema(description = "위원회유형코드", example = "0000", nullable = false, requiredMode = Schema.RequiredMode.REQUIRED)
	private String mbcmtTypeCd;

	@Schema(description = "비고내용", example = "비고", nullable = true, requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private String rmrkCn;

	@Schema(description = "노출여부", example = "Y", nullable = true, requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private String expsrYn;

	@Schema(description = "문항관리노출여부", example = "N", nullable = false, requiredMode = Schema.RequiredMode.REQUIRED)
	private String qitemMngExpsrYn;

	@Schema(description = "승인여부", example = "N", nullable = false, requiredMode = Schema.RequiredMode.REQUIRED)
	private String aprvYn;

	@Schema(description = "조직 상세 목록", nullable = true, requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private List<DmndPlanOgnzDto> dmndPlanOgnzList;

	@Schema(description = "기능 설정 목록", nullable = true, requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private List<DmndPlanFwkStngDto> dmndPlanFwkStngList;

	@Schema(description = "승인 설정 목록", nullable = true, requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private List<DmndPlanAprvStngDto> dmndPlanAprvStngList;

	// 내부 static 클래스 정의
	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	@Builder
	@Schema(description = "요청계획 조직 상세 DTO")
	public static class DmndPlanOgnzDto {
		private String userGroupId;
		private Integer orgzStp;
		private Integer orgzStpSeq;
		private Integer upOrgzNo;
		private Integer orgzNo;
		private String orgzNm;
		private String aprvTrgtYn;
	}

	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	@Builder
	@Schema(description = "요청계획 기능 설정 DTO")
	public static class DmndPlanFwkStngDto {
		private String userGroupId;
		private String fwkCd;
	}

	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	@Builder
	@Schema(description = "요청계획 승인 설정 DTO")
	public static class DmndPlanAprvStngDto {
		private String userGroupId;
		private String fileUldYn;
		private String chckSetYn;
		private String rvwChckSetId;
	}
}
