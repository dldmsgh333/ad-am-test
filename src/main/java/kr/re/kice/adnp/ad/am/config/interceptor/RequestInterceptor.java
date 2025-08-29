package kr.re.kice.adnp.ad.am.config.interceptor;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import kr.re.kice.adnp.ad.am.comm.CHashMap;
import kr.re.kice.adnp.ad.am.comm.enums.HeaderType;
import kr.re.kice.adnp.ad.am.comm.util.BaseUtil;

@Component
public class RequestInterceptor implements HandlerInterceptor {

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
		throws Exception {

		CHashMap cHashMap = new CHashMap();

		//request.parameterMap정보를 CHashMap으로 변환한다.
		Map<String, String[]> parameterMap = request.getParameterMap();
		for (String paramName : parameterMap.keySet()) {
			String[] paramValues = parameterMap.get(paramName);
			/* msjang xss 처리시 프론트와 논의 후 적용. 4/1
			if(paramName.equals("postsCont")) {
				paramValues[0] = BaseUtil.tagToString(paramValues[0],true);
			}
			*/
			if (paramValues.length == 1) {
				cHashMap.put(paramName, paramValues[0]);
			} else {
				cHashMap.put(paramName, paramValues);
			}
		}

		//tenantId 추가
		String tenantId = (String)request.getHeader(HeaderType.TENANT_ID.getName());
		tenantId = "kice";
		//msjang 3/25 임시 생성
		cHashMap.put("tenantId", tenantId);
		cHashMap.put("bindUsrId", 2);
		cHashMap.put("bindLogInId", "admin");

		/* 기존 코드 주석 처리*/
		//request body(raw) 가져오기
		StringBuilder requestBodyBuilder = new StringBuilder();
		BufferedReader bufferedReader = null;
		try {
			bufferedReader = request.getReader();
			String line;
			while ((line = bufferedReader.readLine()) != null) {
				requestBodyBuilder.append(line);
			}

			//body raw값을 cHashMap으로 변환
			if (requestBodyBuilder != null && requestBodyBuilder.length() > 0) {
				BaseUtil.convertMap(cHashMap, BaseUtil.htmlEscapeJsonString(requestBodyBuilder.toString()));
			}
		} catch (IOException e) {
			//ignore
		} finally {
			if (bufferedReader != null) {
				bufferedReader.close();
			}
		}

		// 새로운 코드 추가
		// request body(raw) 가져오기 (ContentCachingRequestWrapper 사용)
		//		final ContentCachingRequestWrapper cachingRequest = (ContentCachingRequestWrapper) request;
		//		if (cachingRequest.getContentAsByteArray().length > 0) {
		//			String requestBody = new String(cachingRequest.getContentAsByteArray(),
		//				request.getCharacterEncoding());
		//			BaseUtil.convertMap(cHashMap, BaseUtil.htmlEscapeJsonString(requestBody));
		//		}

		//공통 변수 적용을 위한 로직 추가 끝
		request.setAttribute("cHashMap", cHashMap);
		return true;
	}

	@Override
	public void postHandle(HttpServletRequest request, HttpServletResponse response, Object object, ModelAndView model)
		throws Exception {
		System.out.println("Handler execution is complete");
	}

	@Override
	public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object object, Exception arg3)
		throws Exception {
		System.out.println("Request is complete");
	}
}
