// RvwCrtrCpstAcartVo.java
package kr.re.kice.adnp.ad.am.base.domain.asi.vo;

import java.math.BigDecimal;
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
 * 검토 기준 구성 정답률 정보 VO
 */
@Schema(description = "검토 기준 구성 정답률 정보")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RvwCrtrCpstAcartVo {

	@Schema(description = "검토_기준_ID", example = "5", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer rvwCrtrSn;

	@Schema(description = "시험지_요청_의뢰_ID", example = "100", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer tsppDmndRqstSn;

	@Schema(description = "시험지_ID", example = "1", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer tsppSn;

	@Schema(description = "등록_사용자_ID", example = "200", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "regUserSn은 필수입니다.")
	private Integer regUserSn;

	@Schema(description = "등록_일시", example = "20250727163000", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "regDt는 필수입니다.")
	@Size(max = 14, message = "regDt는 최대 14자입니다.")
	private String regDt;

	@Schema(description = "수정_사용자_ID", example = "201", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer mdfcnUserSn;

	@Schema(description = "수정_일시", example = "20250727164500", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 14, message = "mdfcnDt는 최대 14자입니다.")
	private String mdfcnDt;

	@Schema(description = "문항_유형_코드", example = "MULTI_CHOICE", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 50, message = "qitemTypeCd는 최대 50자입니다.")
	private String qitemTypeCd;

	@Schema(description = "정답률_코드", example = "A1", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 50, message = "acartCd는 최대 50자입니다.")
	private String acartCd;

	@Schema(description = "문항_개수", example = "20", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer qitemCnt;

	@Schema(description = "기준_점수", example = "80.5", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private BigDecimal crtrScr;

	@Schema(description = "환산_점수", example = "85.0", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private BigDecimal cnvsScr;

	@Schema(description = "배점", example = "5", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer scorScr;

	@Schema(description = "목표_정답률_코드", example = "B2", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 50, message = "goalAcartCd는 최대 50자입니다.")
	private String goalAcartCd;

	@Schema(description = "구성_정답률_ID", example = "1000", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "cpstAcartSn은 필수입니다.")
	private Integer cpstAcartSn;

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
