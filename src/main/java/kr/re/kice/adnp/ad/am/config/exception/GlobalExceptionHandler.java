package kr.re.kice.adnp.ad.am.config.exception;

import org.springframework.web.bind.annotation.ControllerAdvice;

import kr.re.kice.adnp.ad.am.comm.ResponseHandler;
import lombok.RequiredArgsConstructor;

@ControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

	private final ResponseHandler responseHandler;

	//    @ExceptionHandler(BusinessException.class)
	//    public ResponseEntity<Map<String, Object>> handleBusinessException(BusinessException ex) {
	//        Map<String, Object> errorDetails = new HashMap<>();
	//        errorDetails.put("errorCode", ex.getErrorCode());
	//        errorDetails.put("errorMessage", ex.getMessage());
	//        return responseHandler.generateResponse(false, ex.getMessage(), null, errorDetails);
	//    }
	//
	//    @ExceptionHandler(NullPointerException.class)
	//    public ResponseEntity<Map<String, Object>> handleBusinessException(NullPointerException ex) {
	//        Map<String, Object> errorDetails = new HashMap<>();
	//        errorDetails.put("errorCode", "INVALID_VALUE");
	//        errorDetails.put("errorMessage", ex.getMessage());
	//        return responseHandler.generateResponse(false, ex.getMessage(), null, errorDetails);
	//    }
	//
	//    @ExceptionHandler(Exception.class)
	//    public ResponseEntity<Map<String, Object>> handleGenericException(Exception ex) {
	//        Map<String, Object> errorDetails = new HashMap<>();
	//        errorDetails.put("errorCode", "INTERNAL_SERVER_ERROR");
	//        errorDetails.put("errorMessage", "서버 내부 오류가 발생했습니다.");
	//        return responseHandler.generateResponse(
	//			false, "서버 내부 오류가 발생했습니다.", null, errorDetails,
	//			org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR);
	//    }
}
