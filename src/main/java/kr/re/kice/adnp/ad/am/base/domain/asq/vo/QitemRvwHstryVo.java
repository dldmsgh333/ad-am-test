// QitemRvwHstryVo.java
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
 * 문항 검토 이력 정보 VO
 */
@Schema(description = "문항 검토 이력 정보")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QitemRvwHstryVo {

	@Schema(description = "문항_검토_이력_ID", example = "1", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "qitemRvwHstrySn은 필수입니다.")
	private Integer qitemRvwHstrySn;

	@Schema(description = "자료_ID", example = "101", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer dataSn;

	@Schema(description = "사용자_ID", example = "202", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer userSn;

	@Schema(description = "메모", example = "검토 완료", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 4000, message = "memoCn는 최대 4000자입니다.")
	private String memoCn;

	@Schema(description = "날짜_일시", example = "20250727163000", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "rvwDt는 필수입니다.")
	@Size(max = 14, message = "rvwDt는 최대 14자입니다.")
	private String rvwDt;

	@Schema(description = "검토_상태_코드", example = "COMPLETED", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 50, message = "rvwSttsCd는 최대 50자입니다.")
	private String rvwSttsCd;

	@Schema(description = "풀이시간_분", example = "30", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer testPrgrsMi;

	@Schema(description = "풀이시간_초", example = "45", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer testPrgrsSs;

	@Schema(description = "난이도_ID", example = "3", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer difcSn;

	@Schema(description = "검토_차수", example = "1", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer rvwCycl;

	@Schema(description = "블랍_ID", example = "555", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private Integer blobSn;

	@Schema(description = "사용자_답안", example = "답안 내용", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 100, message = "userAnswCn는 최대 100자입니다.")
	private String userAnswCn;

	@Schema(description = "사용자_검수차수", example = "2", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 20, message = "userIgiCycl는 최대 20자입니다.")
	private String userIgiCycl;

	@Schema(description = "사용자_답안_원본", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private String userAnswOrignlCn;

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
