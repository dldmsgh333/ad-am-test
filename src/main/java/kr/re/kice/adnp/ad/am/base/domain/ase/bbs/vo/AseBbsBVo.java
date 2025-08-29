package kr.re.kice.adnp.ad.am.base.domain.ase.bbs.vo;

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
 * 게시판 정보 Vo
 */
@Schema(description = "게시판 정보")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AseBbsBVo {

	@Schema(
		description = "게시판 일련번호",
		example = "1",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotNull(message = "bbsSn은 필수입니다.")
	private Integer bbsSn;

	@Schema(
		description = "게시판 이름",
		example = "공지사항",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotBlank(message = "bbsNm은 비어 있을 수 없습니다.")
	@Size(max = 200, message = "bbsNm은 최대 200자까지 허용됩니다.")
	private String bbsNm;

	@Schema(
		description = "게시판 설명",
		example = "공지사항 게시판입니다.",
		nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED
	)
	@Size(max = 200, message = "bbsExpln은 최대 200자까지 허용됩니다.")
	private String bbsExpln;

	@Schema(
		description = "사용 여부",
		example = "Y",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotBlank(message = "useYn은 필수입니다.")
	@Size(max = 1, message = "useYn은 최대 1자까지 허용됩니다.")
	private String useYn;

	@Schema(
		description = "삭제 여부",
		example = "N",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotBlank(message = "delYn은 필수입니다.")
	@Size(max = 1, message = "delYn은 최대 1자까지 허용됩니다.")
	private String delYn;

	@Schema(
		description = "목록 사용 여부",
		example = "Y",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotBlank(message = "listUseYn은 필수입니다.")
	@Size(max = 1, message = "listUseYn은 최대 1자까지 허용됩니다.")
	private String listUseYn;

	@Schema(
		description = "목록 내용 사용 여부",
		example = "Y",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotBlank(message = "listCnUseYn은 필수입니다.")
	@Size(max = 1, message = "listCnUseYn은 최대 1자까지 허용됩니다.")
	private String listCnUseYn;

	@Schema(
		description = "목록 전체 내용 사용 여부",
		example = "Y",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotBlank(message = "listCnWholYn은 필수입니다.")
	@Size(max = 1, message = "listCnWholYn은 최대 1자까지 허용됩니다.")
	private String listCnWholYn;

	@Schema(
		description = "목록 이미지 사용 여부",
		example = "Y",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotBlank(message = "listImgUseYn은 필수입니다.")
	@Size(max = 1, message = "listImgUseYn은 최대 1자까지 허용됩니다.")
	private String listImgUseYn;

	@Schema(
		description = "첨부파일 사용 여부",
		example = "Y",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotBlank(message = "atflUseYn은 필수입니다.")
	@Size(max = 1, message = "atflUseYn은 최대 1자까지 허용됩니다.")
	private String atflUseYn;

	@Schema(
		description = "첨부파일 개수",
		example = "3",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotNull(message = "atflCnt은 필수입니다.")
	private Integer atflCnt;

	@Schema(
		description = "첨부파일 크기",
		example = "10240",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotNull(message = "atflSz은 필수입니다.")
	private Integer atflSz;

	@Schema(
		description = "새글 알림 사용 여부",
		example = "Y",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotBlank(message = "newNtfcUseYn은 필수입니다.")
	@Size(max = 1, message = "newNtfcUseYn은 최대 1자까지 허용됩니다.")
	private String newNtfcUseYn;

	@Schema(
		description = "작성자명 노출 여부",
		example = "Y",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotBlank(message = "rgtrNmExpsrYn은 필수입니다.")
	@Size(max = 1, message = "rgtrNmExpsrYn은 최대 1자까지 허용됩니다.")
	private String rgtrNmExpsrYn;

	@Schema(
		description = "등록자ID 노출 여부",
		example = "Y",
		nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED
	)
	@Size(max = 1, message = "regUserIdExpsrYn은 최대 1자까지 허용됩니다.")
	private String regUserIdExpsrYn;

	@Schema(
		description = "댓글 사용 여부",
		example = "Y",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotBlank(message = "cmntUseYn은 필수입니다.")
	@Size(max = 1, message = "cmntUseYn은 최대 1자까지 허용됩니다.")
	private String cmntUseYn;

	@Schema(
		description = "본문 HTML 허용 여부",
		example = "N",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotBlank(message = "pstatHtmlUseYn은 필수입니다.")
	@Size(max = 1, message = "pstatHtmlUseYn은 최대 1자까지 허용됩니다.")
	private String pstatHtmlUseYn;

	@Schema(
		description = "읽기 권한 여부",
		example = "Y",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotBlank(message = "rdngPrmYn은 필수입니다.")
	@Size(max = 1, message = "rdngPrmYn은 최대 1자까지 허용됩니다.")
	private String rdngPrmYn;

	@Schema(
		description = "의견 작성 여부",
		example = "N",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotBlank(message = "comYn은 필수입니다.")
	@Size(max = 1, message = "comYn은 최대 1자까지 허용됩니다.")
	private String comYn;

	@Schema(
		description = "설문 사용 여부",
		example = "Y",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotBlank(message = "prdUseYn은 필수입니다.")
	@Size(max = 1, message = "prdUseYn은 최대 1자까지 허용됩니다.")
	private String prdUseYn;

	@Schema(
		description = "상단공지 사용 여부",
		example = "Y",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotBlank(message = "upendNtcUseYn은 필수입니다.")
	@Size(max = 1, message = "upendNtcUseYn은 최대 1자까지 허용됩니다.")
	private String upendNtcUseYn;

	@Schema(
		description = "설문 분류 사용 여부",
		example = "Y",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotBlank(message = "srvyClsfUseYn은 필수입니다.")
	@Size(max = 1, message = "srvyClsfUseYn은 최대 1자까지 허용됩니다.")
	private String srvyClsfUseYn;

	@Schema(
		description = "답변 사용 여부",
		example = "Y",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotBlank(message = "ansUseYn은 필수입니다.")
	@Size(max = 1, message = "ansUseYn은 최대 1자까지 허용됩니다.")
	private String ansUseYn;

	@Schema(
		description = "답변 허용 개수",
		example = "1",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotNull(message = "ansPrmCnt은 필수입니다.")
	private Integer ansPrmCnt;

	@Schema(
		description = "답변 목록 사용 여부",
		example = "Y",
		nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED
	)
	@Size(max = 1, message = "ansListUseYn은 최대 1자까지 허용됩니다.")
	private String ansListUseYn;

	@Schema(
		description = "대상 지정 여부",
		example = "Y",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotBlank(message = "trgtDsgnYn은 필수입니다.")
	@Size(max = 1, message = "trgtDsgnYn은 최대 1자까지 허용됩니다.")
	private String trgtDsgnYn;

	@Schema(
		description = "대상 기간 지정 여부",
		example = "Y",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotBlank(message = "trgtDrngDsgnYn은 필수입니다.")
	@Size(max = 1, message = "trgtDrngDsgnYn은 최대 1자까지 허용됩니다.")
	private String trgtDrngDsgnYn;

	@Schema(
		description = "메인화면 노출 여부",
		example = "Y",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotBlank(message = "mscrnExpsrYn은 필수입니다.")
	@Size(max = 1, message = "mscrnExpsrYn은 최대 1자까지 허용됩니다.")
	private String mscrnExpsrYn;

	@Schema(
		description = "강의 연계 여부",
		example = "N",
		nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED
	)
	@Size(max = 1, message = "lctrLnkgYn은 최대 1자까지 허용됩니다.")
	private String lctrLnkgYn;

	@Schema(
		description = "공개 설정 여부",
		example = "Y",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotBlank(message = "rlsStngYn은 필수입니다.")
	@Size(max = 1, message = "rlsStngYn은 최대 1자까지 허용됩니다.")
	private String rlsStngYn;

	@Schema(
		description = "처리 설정 여부",
		example = "Y",
		nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED
	)
	@Size(max = 1, message = "prcsStngYn은 최대 1자까지 허용됩니다.")
	private String prcsStngYn;

	@Schema(
		description = "시험구분 설정 여부",
		example = "N",
		nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED
	)
	@Size(max = 1, message = "testSeStngYn은 최대 1자까지 허용됩니다.")
	private String testSeStngYn;

	@Schema(
		description = "등록자 고유번호",
		example = "10001",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotNull(message = "regUserSn은 필수입니다.")
	private Integer regUserSn;

	@Schema(
		description = "등록일시 (YYYYMMDDHHMMSS)",
		example = "20250724120000",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotBlank(message = "regDt는 필수입니다.")
	@Size(min = 14, max = 14, message = "regDt는 14자리여야 합니다.")
	private String regDt;

	@Schema(
		description = "최종 수정자 고유번호",
		example = "10002",
		nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED
	)
	private Integer lastMdfcnUserSn;

	@Schema(
		description = "최종 수정일시",
		example = "20250724130000",
		nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED
	)
	@Size(min = 14, max = 14, message = "lastMdfcnDt는 14자리여야 합니다.")
	private String lastMdfcnDt;

	@Schema(
		description = "년도 사용 여부",
		example = "Y",
		nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED
	)
	@Size(max = 1, message = "yrUseYn은 최대 1자까지 허용됩니다.")
	private String yrUseYn;

	@Schema(
		description = "대상 기관지정 여부",
		example = "N",
		nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED
	)
	@Size(max = 1, message = "trgtOgdpDsgnYn은 최대 1자까지 허용됩니다.")
	private String trgtOgdpDsgnYn;

	@Schema(
		description = "관련 일련번호",
		example = "123",
		nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED
	)
	private Integer relSn;

	@Schema(
		description = "관련 게시판명",
		example = "관련 공지사항",
		nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED
	)
	@Size(max = 200, message = "relNm은 최대 200자까지 허용됩니다.")
	private String relNm;

	@Schema(
		description = "관련 주기",
		example = "30",
		nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED
	)
	private Integer relCycl;

	@Schema(
		description = "상위 분류 사용 여부",
		example = "Y",
		nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED
	)
	@Size(max = 1, message = "upClsfUseYn은 최대 1자까지 허용됩니다.")
	private String upClsfUseYn;

	@Schema(
		description = "대상 기간 상세 지정 여부",
		example = "Y",
		nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED
	)
	@Size(max = 1, message = "trgtDrngDsgnDtlYn은 최대 1자까지 허용됩니다.")
	private String trgtDrngDsgnDtlYn;

	@Schema(
		description = "최초 등록자 ID",
		example = "admin",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotBlank(message = "frstRgtrId은 필수입니다.")
	private String frstRgtrId;

	@Schema(
		description = "최초 등록일시",
		example = "2025-07-24T12:00:00",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotNull(message = "frstRegDt은 필수입니다.")
	private Timestamp frstRegDt;

	@Schema(
		description = "최종 등록자 ID",
		example = "admin2",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotBlank(message = "lastRgtrId은 필수입니다.")
	private String lastRgtrId;

	@Schema(
		description = "최종 등록일시",
		example = "2025-07-24T12:30:00",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotNull(message = "lastRegDt은 필수입니다.")
	private Timestamp lastRegDt;
}
