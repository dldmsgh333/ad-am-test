package kr.re.kice.adnp.ad.am.api.examplan.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import kr.re.kice.adnp.ad.am.api.examplan.service.ExamPlanService;
import kr.re.kice.adnp.ad.am.base.swagger.PageableApi;
import kr.re.kice.adnp.ad.am.comm.CHashMap;
import kr.re.kice.adnp.ad.am.comm.ResponseHandler;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "출제 계획 API", description = "출제 계획 API")
@RestController
@RequestMapping("${api.prefix:/api/v1}/exam-plan")
@RequiredArgsConstructor
@Slf4j
public class ExamPlanController {

	private final ResponseHandler responseHandler;
	private final ExamPlanService examPlanService;

	@Operation(summary = "출제계획 목록")
	@PageableApi
	@GetMapping
	public ResponseEntity<Map<String, Object>> list(
		@RequestAttribute("cHashMap")
		CHashMap param) {

		return responseHandler.generateResponse(true, "success", examPlanService.list(param));
	}

	@Operation(summary = "출제계획 조회")
	@GetMapping("/{dmndPlanId}")
	public ResponseEntity<Map<String, Object>> get(
		@RequestAttribute("cHashMap")
		CHashMap param,
		@PathVariable("dmndPlanId")
		String dmndPlanId) {

		param.put("dmndPlanId", dmndPlanId);
		return responseHandler.generateResponse(true, "success", examPlanService.get(param));
	}

	@Operation(summary = "출제계획 등록")
	@PostMapping
	public ResponseEntity<Map<String, Object>> create(
		@RequestAttribute("cHashMap")
		CHashMap param) {

		return responseHandler.generateResponse(true, "success", examPlanService.create(param));
	}

	@Operation(summary = "출제계획 수정")
	@PutMapping("/{dmndPlanId}")
	public ResponseEntity<Map<String, Object>> mod(
		@RequestAttribute("cHashMap")
		CHashMap param,
		@PathVariable("dmndPlanId")
		String dmndPlanId) {

		param.put("dmndPlanId", dmndPlanId);
		return responseHandler.generateResponse(true, "success", examPlanService.mod(param));
	}

	@Operation(summary = "출제계획 삭제")
	@PatchMapping("/{dmndPlanId}")
	public ResponseEntity<Map<String, Object>> remove(
		@RequestAttribute("cHashMap")
		CHashMap param,
		@PathVariable("dmndPlanId")
		String dmndPlanId) {

		param.put("dmndPlanId", dmndPlanId);
		return responseHandler.generateResponse(true, "success", examPlanService.remove(param));
	}
}
