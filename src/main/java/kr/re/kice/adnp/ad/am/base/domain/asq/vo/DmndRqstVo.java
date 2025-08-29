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
 * 요청·의뢰 상세 정보 VO
 */
@Schema(description = "요청·의뢰 상세 정보")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DmndRqstVo {

	@Schema(description = "요청 의뢰 ID", example = "1", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "dmndRqstSn은 필수입니다.")
	private Integer dmndRqstSn;

	@Schema(description = "요청 계획 ID", example = "1", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer dmndPlanSn;

	@Schema(description = "사용자 ID", example = "1", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer userSn;

	@Schema(description = "과목 코드", example = "SUBJ01", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 50, message = "최대 50자입니다.")
	private String sbjctCd;

	@Schema(description = "영역 코드", example = "AREA01", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 50, message = "최대 50자입니다.")
	private String rlmCd;

	@Schema(description = "문항 구분 코드", example = "QT01", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 50, message = "최대 50자입니다.")
	private String qitemSeCd;

	@Schema(description = "학생 반응 유형 코드", example = "RT01", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 50, message = "최대 50자입니다.")
	private String stdntRctnTypeCd;

	@Schema(description = "자료 검색 유형 코드", example = "DS01", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 50, message = "최대 50자입니다.")
	private String dataSrchTypeCd;

	@Schema(description = "역량 대분류 코드", example = "CL01", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 50, message = "최대 50자입니다.")
	private String cpblLclsfCd;

	@Schema(description = "역량 중분류 코드", example = "CM01", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 50, message = "최대 50자입니다.")
	private String cpblMclsfCd;

	@Schema(description = "맥락 코드", example = "CT01", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 50, message = "최대 50자입니다.")
	private String cntxtCd;

	@Schema(description = "성취 기준 코드", example = "SC01", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 50, message = "최대 50자입니다.")
	private String sccsCrtrCd;

	@Schema(description = "평가 기준 코드", example = "EC01", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 50, message = "최대 50자입니다.")
	private String evlCrtrCd;

	@Schema(description = "상위 요청 의뢰 ID", example = "1", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer upDmndRqstSn;

	@Schema(description = "삭제 여부", example = "N", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "delYn은 필수입니다.")
	@Size(max = 1, message = "Y 또는 N")
	private String delYn;

	@Schema(description = "비고", example = "추가 설명", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 4000, message = "최대 4000자입니다.")
	private String rmrkCn;

	@Schema(description = "등록 사용자 ID", example = "1", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer regUserSn;

	@Schema(description = "등록 일시 (yyyyMMddHHmmss)", example = "20250727160000",
		nullable = false, requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "regDt은 필수입니다.")
	@Size(max = 14, message = "14자리여야 합니다.")
	private String regDt;

	@Schema(description = "수정 사용자 ID", example = "1", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer mdfcnUserSn;

	@Schema(description = "수정 일시 (yyyyMMddHHmmss)", example = "20250727163000",
		nullable = true, requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 14, message = "14자리여야 합니다.")
	private String mdfcnDt;

	@Schema(description = "요청 계획 위원 선정 ID", example = "1", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer dmndPlanSlctnMbcmtSn;

	@Schema(description = "최초등록일시", example = "2025-07-27T16:00:00", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "frstRegDt은 필수입니다.")
	private Timestamp frstRegDt;

	@Schema(description = "최종등록일시", example = "2025-07-27T16:00:00", nullable = false,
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
