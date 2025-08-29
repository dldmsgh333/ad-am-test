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
 * 검토 계획 검토자 정보 VO
 */
@Schema(description = "검토 계획 검토자 정보")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RvwPlanRvwrVo {

	@Schema(description = "요청_계획_ID", example = "100", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "dmndPlanSn은 필수입니다.")
	private Integer dmndPlanSn;

	@Schema(description = "사용자ID", example = "200", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "userSn은 필수입니다.")
	private Integer userSn;

	@Schema(description = "학교급", example = "HIGH", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "schlSeCd는 비어 있을 수 없습니다.")
	@Size(max = 50, message = "schlSeCd는 최대 50자입니다.")
	private String schlSeCd;

	@Schema(description = "과목ID", example = "300", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "sbjctSn은 필수입니다.")
	private Integer sbjctSn;

	@Schema(description = "요청계획사용자ID", example = "400", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "dmndPlanUserSn은 필수입니다.")
	private Integer dmndPlanUserSn;

	@Schema(description = "대표여부", example = "Y", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 1, message = "rprsYn는 최대 1자입니다.")
	private String rprsYn;

	@Schema(description = "문항수정여부", example = "N", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 1, message = "qitemMdfcnYn는 최대 1자입니다.")
	private String qitemMdfcnYn;

	@Schema(description = "권한코드", example = "ADMIN", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 30, message = "authrtCd는 최대 30자입니다.")
	private String authrtCd;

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
