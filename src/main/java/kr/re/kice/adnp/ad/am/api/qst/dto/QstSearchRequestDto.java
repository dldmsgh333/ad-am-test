package kr.re.kice.adnp.ad.am.api.qst.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "문항 목록 조회 요청 Dto")
public class QstSearchRequestDto {

	@Schema(description = "페이징 정보")
	private PagingDto pagingInfo;

	@Schema(description = "제목 (검색어)", example = "아")
	private String ttl;

	@Schema(description = "삭제 여부", example = "N", allowableValues = {"Y", "N"})
	private String delYn;

	@Schema(description = "문항세부유형(문항템플릿) (14개 코드 값 중 1)", example = "QMSC")
	private String qKind;
}
