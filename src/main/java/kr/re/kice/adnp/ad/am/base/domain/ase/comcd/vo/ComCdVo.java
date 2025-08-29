package kr.re.kice.adnp.ad.am.base.domain.ase.comcd.vo;

import java.io.Serializable;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "공통 코드 정보")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ComCdVo implements Serializable {

	private static final long serialVersionUID = 1L;

	@Schema(
		description = "주 코드",
		example = "MAIN01",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotBlank(message = "mainCd는 필수입니다.")
	private String mainCd;

	@Schema(
		description = "부 코드",
		example = "SUB01",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotBlank(message = "anxCd는 필수입니다.")
	private String anxCd;

	@Schema(
		description = "공통 코드 이름",
		example = "예시코드",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotBlank(message = "comCdNm은 필수입니다.")
	@Size(max = 50, message = "최대 50자")
	private String comCdNm;

	@Schema(
		description = "공통 코드 설명",
		example = "공통 코드에 대한 설명입니다.",
		nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED
	)
	private String comCdExpln;

	@Schema(
		description = "공통 코드 값",
		example = "CODE_VALUE_1",
		nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED
	)
	private String comCd;

	@Schema(
		description = "사용 여부 (Y/N)",
		example = "Y",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotBlank
	@Size(min = 1, max = 1)
	private String useYn;

	@Schema(
		description = "표시 순서",
		example = "1",
		nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED
	)
	private Integer seq;

	@Schema(
		description = "삭제 여부 (Y/N)",
		example = "N",
		nullable = false,
		requiredMode = Schema.RequiredMode.REQUIRED
	)
	@NotBlank
	@Size(min = 1, max = 1)
	private String delYn;

	@Schema(
		description = "등록 사용자 ID",
		example = "1001",
		nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED
	)
	private Integer regUserSn;

	@Schema(
		description = "등록 일시 (yyyyMMddHHmmss)",
		example = "20250730143000",
		nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED
	)
	private String regDt;

	@Schema(
		description = "수정 사용자 ID",
		example = "1002",
		nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED
	)
	private Integer mdfcnUserSn;

	@Schema(
		description = "수정 일시 (yyyyMMddHHmmss)",
		example = "20250730143500",
		nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED
	)
	private String mdfcnDt;

	@Schema(
		description = "영문 코드 이름",
		example = "Common Code Name",
		nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED
	)
	private String comCdEngNm;

	@Schema(
		description = "영문 코드 설명",
		example = "Description of the common code",
		nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED
	)
	private String comCdEngExpln;
}
