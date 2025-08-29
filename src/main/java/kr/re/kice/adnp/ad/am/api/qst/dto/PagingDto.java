package kr.re.kice.adnp.ad.am.api.qst.dto;

import javax.validation.constraints.Min;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "페이징 요청 정보 Dto")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PagingDto {

	@Schema(
		description = "페이지 번호",
		example = "1",
		defaultValue = "1",
		nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED
	)
	@Builder.Default
	@Min(value = 1, message = "page는 1 이상이어야 합니다.")
	private int page = 1;

	@Schema(
		description = "페이지당 항목 수",
		example = "10",
		defaultValue = "10",
		nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED
	)
	@Builder.Default
	@Min(value = 1, message = "rows는 1 이상이어야 합니다.")
	private int rows = 10;

	@Schema(
		description = "정렬 대상 컬럼명",
		example = "titl",
		nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED
	)
	private String sidx;

	@Schema(
		description = "페이징 기능 적용 여부",
		example = "true",
		defaultValue = "true",
		nullable = true,
		requiredMode = Schema.RequiredMode.NOT_REQUIRED
	)
	@Builder.Default
	private boolean paging = true;
}
