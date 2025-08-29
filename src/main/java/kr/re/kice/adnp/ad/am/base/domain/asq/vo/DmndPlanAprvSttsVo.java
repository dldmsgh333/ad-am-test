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
 * 학력진단출제승인현황 VO
 */
@Schema(description = "학력진단출제승인현황")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DmndPlanAprvSttsVo {

	@Schema(description = "승인그룹번호", example = "1", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "aprvGroupNo는 필수입니다.")
	private Integer aprvGroupNo;

	@Schema(description = "모듈코드", example = "MOD01", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "modCd는 비어 있을 수 없습니다.")
	@Size(max = 10, message = "modCd은 최대 10자까지 입력 가능합니다.")
	private String modCd;

	@Schema(description = "처리코드", example = "PR01", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "prcsCd는 비어 있을 수 없습니다.")
	@Size(max = 4, message = "prcsCd은 최대 4자까지 입력 가능합니다.")
	private String prcsCd;

	@Schema(description = "출제계획일련번호", example = "100", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer dmndPlanSn;

	@Schema(description = "문항일련번호", example = "200", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer qitemSn;

	@Schema(description = "승인순서", example = "1", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "aprvSeq는 필수입니다.")
	private Integer aprvSeq;

	@Schema(description = "사용자그룹코드", example = "AUTH01", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "userGroupCd는 비어 있을 수 없습니다.")
	@Size(max = 30, message = "userGroupCd는 최대 30자까지 입력 가능합니다.")
	private String userGroupCd;

	@Schema(description = "사용자일련번호", example = "300", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer userSn;

	@Schema(description = "승인여부", example = "Y", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 1, message = "aprvYn은 1자만 입력 가능합니다.")
	private String aprvYn;

	@Schema(description = "승인일자", example = "20250731HHMMSS", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 14, message = "aprvYmd은 14자까지 입력 가능합니다.")
	private String aprvYmd;

	@Schema(description = "취소사유", example = "오류로 인한 취소", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 500, message = "rtrcnRsn은 최대 500자까지 입력 가능합니다.")
	private String rtrcnRsn;

	@Schema(description = "취소일자", example = "20250731HHMMSS", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 14, message = "rtrcnYmd은 14자까지 입력 가능합니다.")
	private String rtrcnYmd;

	@Schema(description = "등록일시", example = "20250731HHMMSS", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 14, message = "regDt은 14자까지 입력 가능합니다.")
	private String regDt;

	@Schema(description = "등록사용자일련번호", example = "400", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer regUserSn;

	@Schema(description = "대상사용자일련번호", example = "500", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer trgtUserSn;

	@Schema(description = "최초등록자아이디", example = "admin", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "frstRgtrId는 비어 있을 수 없습니다.")
	@Size(max = 20, message = "frstRgtrId은 최대 20자까지 입력 가능합니다.")
	private String frstRgtrId;

	@Schema(description = "최초등록일시", example = "2025-07-31T18:00:00", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "frstRegDt는 필수입니다.")
	private Timestamp frstRegDt;

	@Schema(description = "최종등록자아이디", example = "admin", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "lastRgtrId는 비어 있을 수 없습니다.")
	@Size(max = 20, message = "lastRgtrId은 최대 20자까지 입력 가능합니다.")
	private String lastRgtrId;

	@Schema(description = "최종등록일시", example = "2025-07-31T18:00:00", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "lastRegDt는 필수입니다.")
	private Timestamp lastRegDt;

}
