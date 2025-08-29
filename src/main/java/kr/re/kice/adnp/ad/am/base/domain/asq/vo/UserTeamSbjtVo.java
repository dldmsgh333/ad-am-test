package kr.re.kice.adnp.ad.am.base.domain.asq.vo;

import java.sql.Timestamp;

import javax.validation.constraints.NotNull;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 사용자 팀 과목 정보 VO
 */
@Schema(description = "사용자 팀 과목 정보")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserTeamSbjtVo {

	@Schema(description = "사용자_팀_ID", example = "1", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "userTeamSn은 필수입니다.")
	private Integer userTeamSn;

	@Schema(description = "과목_코드", example = "101", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "sbjctCd는 필수입니다.")
	private Integer sbjctCd;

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
	@NotNull(message = "frstRgtrId는 필수입니다.")
	private String frstRgtrId;

	@Schema(description = "최종등록자아이디", example = "SYSTEM", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "lastRgtrId는 필수입니다.")
	private String lastRgtrId;

}
