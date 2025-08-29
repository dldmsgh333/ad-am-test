package kr.re.kice.adnp.ad.am.comm;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class ResponseHandler {

	/**
	 * 기존 3개 인자 호출용 오버로드
	 */
	public ResponseEntity<Map<String, Object>> generateResponse(
		boolean success,
		String message,
		Object data) {
		return generateResponse(success, message, data, null, HttpStatus.OK);
	}

	/**
	 * 기존 4개 인자 호출용 오버로드
	 */
	public ResponseEntity<Map<String, Object>> generateResponse(
		boolean success,
		String message,
		Object data,
		Map<String, Object> errorMap) {
		return generateResponse(success, message, data, errorMap, HttpStatus.OK);
	}

	/**
	 * HttpStatus 지정 가능 최하위 메서드
	 */
	public ResponseEntity<Map<String, Object>> generateResponse(
		boolean success,
		String message,
		Object data,
		Map<String, Object> errorMap,
		HttpStatus status) {

		Map<String, Object> body = new LinkedHashMap<>();
		// 1) 응답 시각
		body.put("timestamp", LocalDateTime.now());
		// 2) HTTP 상태 코드
		body.put("status", status.value());
		// 3) 성공 여부, 메시지, 데이터
		body.put("success", success);
		body.put("message", message);
		body.put("data", data);
		// 4) 에러 정보 (실패 시)
		if (errorMap != null) {
			body.put("error", errorMap);
		}

		return ResponseEntity
			.status(status)
			.body(body);
	}
}
