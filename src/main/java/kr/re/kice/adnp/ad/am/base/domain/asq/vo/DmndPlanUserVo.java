package kr.re.kice.adnp.ad.am.base.domain.asq.vo;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "요청계획 사용자 정보")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DmndPlanUserVo implements Serializable {

	private static final long serialVersionUID = 1L;

	@Schema(description = "요청계획사용자아이디", example = "DMP202508250000000001", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "요청계획사용자아이디는 필수입니다.")
	private String dmndPlanUserId;

	@Schema(description = "요청계획아이디", example = "DMP202508250000000001", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "요청계획아이디는 필수입니다.")
	private String dmndPlanId;

	@Schema(description = "사용자번호", example = "10001", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "사용자번호는 필수입니다.")
	private Long userNo;

	@Schema(description = "사용자명", example = "홍길동", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "사용자명은 필수입니다.")
	@Size(max = 100, message = "사용자명은 최대 100자까지 가능합니다.")
	private String userNm;

	@Schema(description = "교과목코드", example = "MATH01", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 10, message = "교과목코드는 최대 10자까지 가능합니다.")
	private String coursCd;

	@Schema(description = "사용자그룹코드", example = "GRP01", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 50, message = "사용자그룹코드는 최대 50자까지 가능합니다.")
	private String userGroupCd;

	@Schema(description = "기능코드", example = "FWK001", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 50, message = "기능코드는 최대 50자까지 가능합니다.")
	private String fwkCd;

	@Schema(description = "대표여부", example = "Y", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private String rprsYn;

	@Schema(description = "문항수정권한여부", example = "N", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private String qitemMdfcnAuthrtYn;

	@Schema(description = "위원확정여부", example = "N", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private String mbcmtCfmtnYn;

	@Schema(description = "의뢰확정여부", example = "Y", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private String rqstCfmtnYn;

	@Schema(description = "의뢰확정일시", example = "20250825103000", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private String rqstCfmtnDt;

	@Schema(description = "위원확정일시", example = "20250825104500", nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private String mbcmtCfmtnDt;

	@Schema(description = "최초등록일시", example = "2025-08-25 10:00:00", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "최초등록일시는 필수입니다.")
	private Timestamp frstRegDt;

	@Schema(description = "최종등록일시", example = "2025-08-25 11:00:00", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "최종등록일시는 필수입니다.")
	private Timestamp lastRegDt;

	@Schema(description = "최초등록자아이디", example = "SYSTEM", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "최초등록자아이디는 필수입니다.")
	private String frstRgtrId;

	@Schema(description = "최종등록자아이디", example = "SYSTEM", nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "최종등록자아이디는 필수입니다.")
	private String lastRgtrId;
}
