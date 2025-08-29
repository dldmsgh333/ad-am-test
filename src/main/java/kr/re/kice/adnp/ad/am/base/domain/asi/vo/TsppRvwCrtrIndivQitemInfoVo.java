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
 * 검사지구성기준비공통문항정보 VO
 */
@Schema(description = "검사지구성기준비공통문항정보")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TsppRvwCrtrIndivQitemInfoVo {

	@Schema(description = "시험지_요청_의뢰_ID", example = "10", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "tsppDmndRqstSn은 필수입니다.")
	private Integer tsppDmndRqstSn;

	@Schema(description = "검토_기준_ID", example = "1", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "rvwCrtrSn은 필수입니다.")
	private Integer rvwCrtrSn;

	@Schema(description = "시험지_ID", example = "5", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "tsppSn은 필수입니다.")
	private Integer tsppSn;

	@Schema(description = "과목_코드", example = "200", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "sbjctCd은 필수입니다.")
	private Integer sbjctCd;

	@Schema(description = "문항_번호", example = "3", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "qitemNo은 필수입니다.")
	private Integer qitemNo;

	@Schema(description = "문항_코드", example = "Q123", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 4000, message = "qitemCd는 최대 4000자입니다.")
	private String qitemCd;

	@Schema(description = "문항_점수_유형", example = "A", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 50, message = "qitemScrTypeCd는 최대 50자입니다.")
	private String qitemScrTypeCd;

	@Schema(description = "자료_ID", example = "7", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "dataSn은 필수입니다.")
	private Integer dataSn;

	@Schema(description = "문항_종류", example = "X", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 1, message = "qitemKndCd는 최대 1자입니다.")
	private String qitemKndCd;

	@Schema(description = "영역_코드", example = "10", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer rlmCd;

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
