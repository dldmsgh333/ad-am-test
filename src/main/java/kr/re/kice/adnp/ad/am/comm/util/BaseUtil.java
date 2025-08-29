package kr.re.kice.adnp.ad.am.comm.util;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.lang.annotation.Annotation;
import java.lang.management.ManagementFactory;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.sql.Clob;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.management.MBeanServer;
import javax.management.MalformedObjectNameException;
import javax.management.ObjectName;
import javax.management.Query;
import javax.script.ScriptException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.util.HtmlUtils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.pagehelper.page.PageMethod;
import com.github.pagehelper.util.StringUtil;
import com.google.common.base.CaseFormat;

import kr.re.kice.adnp.ad.am.api.qst.dto.PagingDto;
import kr.re.kice.adnp.ad.am.comm.CHashMap;
import kr.re.kice.adnp.ad.am.config.exception.BusinessException;

/**
 *
 *
 * @date : 2016. 2. 26.
 */
public class BaseUtil {

	private static Logger logger = LoggerFactory.getLogger(BaseUtil.class);

	private static final String DATE_START_TIME = "000000";
	private static final String DATE_END_TIME = "235959";

	private static ThreadLocal<CHashMap> threadLocal = new ThreadLocal<CHashMap>();
	private static ObjectMapper objectMapper = new ObjectMapper();
	public static CHashMap globalValues = new CHashMap();
	private static String hostAddress = "";
	private static String hostPort = "";

	// private static RedisTemplate<String, Object> redisTemplate;

	private static String redisNamespace;

	public static void putGlobalValue(String key, Object value) {
		synchronized (globalValues) {
			globalValues.put(key, value);
		}
	}

	public static Object getGlobalValue(String key) {
		synchronized (globalValues) {
			return globalValues.get(key);
		}
	}

	public static boolean getBooleanGlobalValue(String key) {
		synchronized (globalValues) {
			return globalValues.getBoolean(key);
		}
	}

	public static CHashMap getCHashMapGlobalValue(String key, CHashMap defaultValue) {
		synchronized (globalValues) {
			return globalValues.getCHashMap(key, defaultValue);
		}
	}

	public static void removeGlobalValue(String key) {
		synchronized (globalValues) {
			globalValues.remove(key);
		}
	}

	/**
	 * request Scorp 주기에서 사용 할 수 있는 전역 Map이다.
	 *
	 * @return
	 */
	public static CHashMap getMap() {
		CHashMap map = threadLocal.get();

		if (map == null) {
			map = new CHashMap();

			threadLocal.set(map);
		}

		return map;
	}

	/**
	 * request Scorp 주기에서 사용 할 수 있는 전역 Map의 리소스를 제거 한다.
	 */
	public static void destroyMap() {
		threadLocal.remove();
	}

	/**
	 * HttpServletRequest 객체를 반환 한다.
	 *
	 * @return
	 * @throws Exception
	 */
	public static HttpServletRequest getRequest() {
		try {
			return (HttpServletRequest)((ServletRequestAttributes)RequestContextHolder.currentRequestAttributes())
				.getRequest();
		} catch (Exception ex) {
			//ignoe
		}
		return null;
	}

	public static HttpServletResponse getResponse() {
		try {
			return (HttpServletResponse)((ServletRequestAttributes)RequestContextHolder.currentRequestAttributes())
				.getResponse();
		} catch (Exception ex) {
			//ignoe
		}
		return null;
	}

	/**
	 * 날짜/시간을 가져온다.
	 */
	@SuppressWarnings("unchecked")
	public static <T> T getDate() {
		return (T)new Date();
	}

	/**
	 * 날짜/시간을 가져온다.
	 * 	 *
	 * @param format : yyyy-MM-dd HH:mm:ss 형식
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public static <T> T getDate(String format) {
		return (T)new SimpleDateFormat(format).format(Calendar.getInstance().getTime()).toString();
	}

	/**
	 * yyyy-MM-dd HH:mm:ss 형식의 날짜/시간을 가져온다.
	 *
	 * @param format
	 * @return
	 */
	public static String getDateString() {
		return BaseUtil.getDateString("yyyy-MM-dd HH:mm:ss");
	}

	/**
	 * 날짜/시간을 foramt 형식으로 가져온다.
	 *
	 * @param format : yyyy-MM-dd HH:mm:ss 형식
	 * @return
	 */
	public static String getDateString(String format) {
		return new SimpleDateFormat(format).format(new Date()).toString();
	}

	/**
	 * 날짜/시간 타입을 yyyy-MM-dd HH:mm:ss 형식으로 변환하여 반환 한다.
	 *
	 * @param date
	 * @return
	 */
	public static String dateToString(Date date) {
		if (date != null) {
			return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(date).toString();
		}
		return "";
	}

	/**
	 * 날짜/시간 타입을 yyyy-MM-dd 형식으로 변환하여 반환 한다.
	 *
	 * @param date
	 * @return
	 */
	public static String dateToDateString(Date date) {
		if (date != null) {
			return new SimpleDateFormat("yyyy-MM-dd").format(date).toString();
		}
		return "";
	}

	/**
	 * 날짜/시간 타입을 HH:mm:ss 형식으로 변환하여 반환 한다.
	 *
	 * @param date
	 * @return
	 */
	public static String dateToTimeString(Date date) {
		if (date != null) {
			return new SimpleDateFormat("HH:mm:ss").format(date).toString();
		}
		return "";
	}

	/**
	 * 날짜/시간 타입을 format 형식으로 변환하여 반환 한다.
	 *
	 * @param date
	 * @param format : yyyy-MM-dd HH:mm:ss 형식
	 * @return
	 */
	public static String dateToString(Date date, String format) {
		if (date != null) {
			return new SimpleDateFormat(format).format(date).toString();
		}
		return "";
	}

	/**
	 * 현재 request에 속한 param Map 객체를 반환 한다.
	 *
	 * @return
	 */
	public static CHashMap getRequestParam() {
		return getRequestParam(getRequest());
	}

	/**
	 * 현재 request에 속한 param Map 객체를 반환 한다.
	 *
	 * @return
	 */
	public static CHashMap getRequestParam(HttpServletRequest request) {
		CHashMap param = (CHashMap)request.getAttribute("request-param");

		if (param == null) {
			try {
				//param = ParameterFilter.setParam(request, getResponse());
				param = (CHashMap)request.getAttribute("requestParam");
			} catch (Exception ex) {
				throw new RuntimeException(ex);
			}
		}
		return param;
	}

	/**
	 * 현재 request에 속한 param Map의 KEY 중 key의 존재 여부
	 *
	 * @param key
	 * @return
	 */
	public static boolean containsParamData(String key) {
		return ((CHashMap)getRequest().getAttribute("request-param")).containsKey(key);
	}

	/**
	 * 현재 request에 속한 param CHashMap에서 key에 해당하는 Object를 반환
	 *
	 * @param key
	 * @return
	 */
	public static Object getRequestParamObject(String key) {
		return ((CHashMap)getRequest().getAttribute("request-param")).get(key);
	}

	/**
	 * 현재 request에 속한 param CHashMap에서 key에 해당하는 String을 반환
	 *
	 * @param key
	 * @return
	 */
	public static String getRequestParamData(String key) {
		return ((CHashMap)getRequest().getAttribute("request-param")).getString(key);
	}

	/**
	 * 현재 request에 속한 param CHashMap에 key와 value를 할당
	 *
	 * @param key
	 * @param value
	 * @return
	 */
	public static void setRequestParamData(String key, Object value) {
		getRequestParam().put(key, value);
	}

	/**
	 * 현재 세션의 Attribute에서 name에 해당하는 int를 반환
	 *
	 * @param name
	 * @return
	 */
	public static int getSessionAttributeInt(String name) {
		return getSessionAttributeInt(name, 0);
	}

	/**
	 * 현재 세션의 Attribute에서 name에 해당하는 int를 반환
	 *
	 * @param name
	 * @return
	 */
	public static int getSessionAttributeInt(HttpServletRequest request, String name) {
		return getSessionAttributeInt(request, name, 0);
	}

	/**
	 * 현재 세션의 Attribute에서 name에 해당하는 int를 반환하며 값이 없다면 defaulValue를 반환
	 *
	 * @param name
	 * @param defaulValue
	 * @return
	 */
	public static int getSessionAttributeInt(String name, int defaulValue) {
		return getSessionAttributeInt(getRequest(), name, defaulValue);
	}

	/**
	 * 현재 세션의 Attribute에서 name에 해당하는 int를 반환하며 값이 없다면 defaulValue를 반환
	 *
	 * @param name
	 * @param defaulValue
	 * @return
	 */
	public static int getSessionAttributeInt(HttpServletRequest request, String name, int defaulValue) {
		Object obj = getSessionAttribute(name);
		if (obj != null) {
			return Integer.valueOf(obj.toString());
		}
		return defaulValue;
	}

	/**
	 * 현재 세션의 Attribute에서 name에 해당하는 String을 반환
	 *
	 * @param name
	 * @return
	 */
	public static String getSessionAttributeString(String name) {
		return getSessionAttributeString(name, "");
	}

	/**
	 * 현재 세션의 Attribute에서 name에 해당하는 String을 반환
	 *
	 * @param name
	 * @return
	 */
	public static String getSessionAttributeString(HttpServletRequest request, String name) {
		return getSessionAttributeString(request, name, "");
	}

	/**
	 * 현재 세션의 Attribute에서 name에 해당하는 String을 반환하며 값이 없다면 defaulValue를 반환
	 *
	 * @param name
	 * @param defaulValue
	 * @return
	 */
	public static String getSessionAttributeString(String name, String defaulValue) {
		return getSessionAttributeString(getRequest(), name, defaulValue);
	}

	/**
	 * 현재 세션의 Attribute에서 name에 해당하는 String을 반환하며 값이 없다면 defaulValue를 반환
	 *
	 * @param name
	 * @param defaulValue
	 * @return
	 */
	public static String getSessionAttributeString(HttpServletRequest request, String name, String defaulValue) {
		Object obj = getSessionAttribute(request, name);
		if (obj != null) {
			return obj.toString();
		}
		return defaulValue;
	}

	/**
	 * 현재 세션의 Attribute에서 name에 해당하는 Object를 반환
	 *
	 * @param name
	 * @return
	 */
	public static Object getSessionAttribute(String name) {
		return getSessionAttribute(name, null);
	}

	/**
	 * 현재 세션의 Attribute에서 name에 해당하는 Object를 반환하며 값이 없다면 defaulValue를 반환
	 *
	 * @param name
	 * @param defaulValue
	 * @return
	 */
	public static Object getSessionAttribute(String name, Object defaulValue) {
		return getSessionAttribute(getRequest(), name, defaulValue);
	}

	/**
	 * 현재 세션의 Attribute에서 name에 해당하는 Object를 반환하며 값이 없다면 defaulValue를 반환
	 *
	 * @param name
	 * @param defaulValue
	 * @return
	 */
	public static Object getSessionAttribute(HttpServletRequest request, String name) {
		return getSessionAttribute(request, name, null);
	}

	/**
	 * 현재 세션의 Attribute에서 name에 해당하는 Object를 반환하며 값이 없다면 defaulValue를 반환
	 *
	 * @param name
	 * @param defaulValue
	 * @return
	 */
	public static Object getSessionAttribute(HttpServletRequest request, String name, Object defaulValue) {
		HttpSession httpSession = request.getSession();
		if (httpSession != null) {
			if (httpSession.getAttribute(name) == null) {
				return defaulValue;
			} else {
				return httpSession.getAttribute(name);
			}
		} else {
			return defaulValue;
		}
	}

	/**
	 * 현재 세션의 Attribute에서 name에 해당하는 value를 할당
	 *
	 * @param name
	 * @param value
	 * @return
	 */
	public static void setSessionAttribute(String name, Object value) {
		setSessionAttribute(getRequest(), name, value);
	}

	/**
	 * 현재 세션의 Attribute에서 name에 해당하는 value를 할당
	 *
	 * @param name
	 * @param value
	 * @return
	 */
	public static void setSessionAttribute(HttpServletRequest request, String name, Object value) {
		HttpSession httpSession = request.getSession();
		if (httpSession != null) {
			httpSession.setAttribute(name, value);
		}
	}

	/**
	 * 현재 세션의 Attribute에서 name에 해당하는 value를 삭제
	 *
	 * @param name
	 * @param value
	 * @return
	 */
	public static void removeSessionAttribute(String name) {
		removeSessionAttribute(getRequest(), name);
	}

	/**
	 * 현재 세션의 Attribute에서 name에 해당하는 value를 삭제
	 *
	 * @param name
	 * @param value
	 * @return
	 */
	public static void removeSessionAttribute(HttpServletRequest request, String name) {
		HttpSession httpSession = request.getSession();
		if (httpSession != null) {
			httpSession.removeAttribute(name);
		}
	}

	/**
	 * 현재 세션의 Id를 반환
	 *
	 * @param name
	 * @return
	 */
	public static String getSessionId() {
		return getSessionId(getRequest());
	}

	/**
	 * 현재 세션의 Id를 반환
	 *
	 * @param name
	 * @return
	 */
	public static String getSessionId(HttpServletRequest request) {
		HttpSession httpSession = request.getSession();
		if (httpSession != null) {
			return httpSession.getId();
		} else {
			return "";
		}
	}

	/**
	 * 현재 request의 Attribute에서 페이징 정보 객체를 반환
	 *
	 * @return
	 */
	public static PagingInfo getPagingInfo() {
		HttpServletRequest request = getRequest();
		if (request != null) {
			return (PagingInfo)request.getAttribute("paging-info");
		}
		return null;
	}

	public static String getRequestMappingAnnotationValue(Class<?> cls) {
		return BaseUtil.getRequestMappingAnnotationValue(cls.getAnnotation(RequestMapping.class));
	}

	public static String getRequestMappingAnnotationValue(Annotation annotation) {
		String value = null;
		if (annotation != null && RequestMapping.class.isAssignableFrom(annotation.getClass()) == true) {
			RequestMapping requestMapping = (RequestMapping)annotation;
			if (requestMapping.value().length > 0) {
				value = requestMapping.value()[0];
			}
		}
		return value;
	}

	/**
	 * value 값이 숫자인지 여부
	 *
	 * @param param
	 * @param key
	 * @return
	 */
	public static boolean isNumber(Object value) {
		if (value == null) {
			return false;
		} else {
			return StringUtils.isNumeric(value.toString());
		}
	}

	/**
	 * Map 객체를 json 문자열로 반환
	 *
	 * @param map
	 * @return
	 */
	public static String convertJsonString(Object obj) {
		try {
			return BaseUtil.convertJsonStringEx(obj);
		} catch (JsonProcessingException e) {
			logger.error("오류가 발생했습니다.");
		}
		return "";
	}

	/**
	 * Map 객체를 json 문자열로 반환
	 *
	 * @param map
	 * @return
	 * @throws JsonProcessingException
	 */
	public static String convertJsonStringEx(Object obj) throws JsonProcessingException {
		return BaseUtil.objectMapper.writeValueAsString(obj);
	}

	/**
	 * Map 객체를 json 문자열로 반환
	 *
	 * @param map
	 * @return
	 * @throws JsonProcessingException
	 */
	public static String convertJsonString(Map<?, ?> map) throws JsonProcessingException {
		return BaseUtil.objectMapper.writeValueAsString(map);
	}

	/**
	 * jsonString을 CHashMap 객체로 반환
	 *
	 * @param map
	 * @return
	 * @throws IOException
	 */
	public static CHashMap convertMap(CHashMap map, String jsonString) throws IOException {
		if (map == null) {
			map = new CHashMap();
		}
		map.putAll(BaseUtil.objectMapper.readValue(jsonString, CHashMap.class));
		return map;
	}

	//json 문자열 xss처리
	public static String htmlEscapeJsonString(String jsonString) {
		// JSON 문자열을 객체로 파싱
		if (jsonString == null) {
			return null;
		}
		String htmlEscapeJson = jsonString;
		try {
			Pattern ptrn = Pattern.compile("\"(.*?)\"");
			Matcher matcher = ptrn.matcher(jsonString);
			while (matcher.find()) {
				String value = matcher.group(1);
				String sanitizedValue = HtmlUtils.htmlEscape(value);
				htmlEscapeJson = htmlEscapeJson.replace(value, sanitizedValue);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return htmlEscapeJson;
	}

	/**
	 * jsonString을 CHashMap 객체로 반환
	 *
	 * @param map
	 * @return
	 * @throws IOException
	 */
	public static CHashMap convertMap(String jsonString) throws IOException {
		return BaseUtil.objectMapper.readValue(jsonString, CHashMap.class);
	}

	/**
	 * jsonString을 CHashMap 객체로 반환
	 *
	 * @param map
	 * @return
	 * @throws IOException
	 */
	public static CHashMap convertMap(String jsonString, CHashMap defaultValue) {
		try {
			return BaseUtil.convertMap(jsonString);
		} catch (IOException e) {
			logger.error("오류가 발생했습니다.");
		}

		return defaultValue;
	}

	/**
	 * jsonString을 List 객체로 반환
	 *
	 * @param map
	 * @return
	 * @throws IOException
	 */
	public static List convertList(String jsonString) throws IOException {
		return BaseUtil.objectMapper.readValue(jsonString, List.class);
	}

	/**
	 * jsonString을 List 객체로 반환
	 *
	 * @param map
	 * @return
	 * @throws IOException
	 */
	public static List convertList(String jsonString, List defaultValue) {
		try {
			return BaseUtil.convertList(jsonString);
		} catch (IOException e) {
			logger.error("오류가 발생했습니다.");
		}
		return defaultValue;
	}

	/**
	 * 현재 request에 해당하는 클라이언트의 접속 IP를 반환
	 *
	 * @return
	 */
	public static String getRemoteAddr() {
		return getRemoteAddr(getRequest());
	}

	/**
	 * request에 해당하는 클라이언트의 접속 IP를 반환
	 *
	 * @param request
	 * @return
	 */
	public static String getRemoteAddr(HttpServletRequest request) {
		String ip = request.getHeader("X-Forwarded-For");
		if (ip != null && ip.indexOf(",") > -1) { //nginx를 거치면 ip가 여려개가 붙어 나온다.
			ip = ip.replaceAll(" ", "");
			ip = ip.split(",")[0];
		}
		if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
			ip = request.getHeader("Proxy-Client-IP");
		}
		if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
			ip = request.getHeader("WL-Proxy-Client-IP");
		}
		if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
			ip = request.getHeader("HTTP_CLIENT_IP");
		}
		if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
			ip = request.getHeader("HTTP_X_FORWARDED_FOR");
		}
		if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
			ip = request.getHeader("X-Real-IP");
		}
		if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
			ip = request.getHeader("X-RealIP");
		}
		if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
			ip = request.getHeader("REMOTE_ADDR");
		}
		if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
			ip = request.getRemoteAddr();
		}
		return ip;
	}

	public static String getHostAddr() {
		if (hostAddress.equals("")) {
			try {
				InetAddress ip = InetAddress.getLocalHost();
				hostAddress = ip.getHostAddress();
			} catch (UnknownHostException e) {
				logger.error("오류가 발생했습니다.");
			}
		}
		return hostAddress;
	}

	public static String getHostPort() {
		if (hostPort.equals("")) {
			MBeanServer beanServer = ManagementFactory.getPlatformMBeanServer();
			Set<ObjectName> objectNames;
			try {
				objectNames = beanServer.queryNames(
					new ObjectName(
						"*:type=Connector,*"),
					Query.match(Query.attr("protocol"), Query.value("HTTP/1.1")));
				hostPort = objectNames.iterator().next().getKeyProperty("port");
			} catch (MalformedObjectNameException e) {
				logger.error("오류가 발생했습니다.");
			}
		}

		return hostPort;
	}

	public static String getDatabaseType(String driverClassName) {
		String databaseType = "mssql";

		if (driverClassName.endsWith("OracleDriver") == true) {
			databaseType = "oracle";
		} else if (driverClassName.startsWith("org.mariadb") == true) {
			databaseType = "mariadb";
		}

		return databaseType;
	}

	public static String checkNull(Object obj) {
		try {
			String str = String.valueOf(obj);
			return checkNull(str, "");
		} catch (Exception e) {
			return "";
		}
	}

	public static String checkNull(Object obj, String replaceStr) {
		try {
			String str = String.valueOf(obj);
			return checkNull(str, replaceStr);
		} catch (Exception e) {
			return "";
		}
	}

	public static String checkNull(String str) {
		return checkNull(str, "");
	}

	public static String checkNull(String str, String replaceStr) {
		if (str == null || "".equals(str)) {
			return replaceStr;
		} else {
			return str;
		}
	}

	/**
	 * <PRE>
	 * 문자열로 부터 주어진 char가 위치한 마지막 위치 이후 문자열을 구한다.
	 * 예로 파일 확장자를 구할때.
	 * </PRE>
	 *
	 * @param String strFileName
	 * @param String fildChar
	 * @return	String
	 */
	public static String extendDivision(String strFileName, String findChar) {

		String strExtend = "";
		if (strExtend == null || findChar == null) {
			return strExtend;
		}

		try {
			int intFileLen = strFileName.length();
			int intdot = strFileName.lastIndexOf(findChar);

			if (intdot >= 0) {
				strExtend = strFileName.substring(intdot + 1, intFileLen);
			}

		} catch (Exception e) {
			logger.error("오류가 발생했습니다.");
		}

		return strExtend;
	}

	public static String ntb(String str) {
		return ntb(str, "");
	}

	public static String ntb(String str, String replaceStr) {

		if (str == null || "".equals(str)) {
			return replaceStr;
		} else {
			return str;
		}
	}

	/**
	 * HTML로 작성된 문자열 중 '>', '<'를 '&lt;', '&gt;'로 변환한다.
	 *
	 * @param html
	 * @return
	 */
	public static String tagToString(String html, boolean enterProc) {

		String retValue = HtmlUtils.htmlEscape(html);
		return retValue;
	}

	public static String customSpecialChar(String value) {

		try {
			value = value.replaceAll("&Dagger;", "\\‡"); //특수문자 처리를 위해
			value = value.replaceAll("&harr;", "\\↔"); //특수문자 처리를 위해
			value = value.replaceAll("_SC%24", "\\$"); //특수문자 처리를 위해
			value = value.replaceAll("_SC%25", "\\&"); //특수문자 처리를 위해
		} catch (Exception e) {
			//ignore
		}

		return value;
	}

	public static String convertHtmlCharacter(String data) {
		try {
			String rtn = customSpecialChar(data);
			//rtn = rtn.replaceAll("amp;", "");
			rtn = rtn.replaceAll("&nbsp;", " ");
			rtn = rtn.replaceAll("&lt;", "<");
			rtn = rtn.replaceAll("&gt;", ">");
			rtn = rtn.replaceAll("&apos;", "'");
			rtn = rtn.replaceAll("&quot;", "\"");
			rtn = rtn.replaceAll("&amp;", "&");
			rtn = rtn.replaceAll("&#39;", "'");
			rtn = rtn.replaceAll("&hellip;", "…");
			rtn = rtn.replaceAll("&nbsp;", " ");
			rtn = rtn.replaceAll("&lsquo;", "‘");
			rtn = rtn.replaceAll("&rsquo;", "’");
			rtn = rtn.replaceAll("&ldquo;", "“");
			rtn = rtn.replaceAll("&rdquo;", "”");
			rtn = rtn.replaceAll("&ndash;", "–");
			rtn = rtn.replaceAll("&times;", "×");
			rtn = rtn.replaceAll("&divide;", "÷");
			rtn = rtn.replaceAll("&minus;", "?");
			rtn = rtn.replaceAll("&sim;", "∼");
			rtn = rtn.replaceAll("  ", " ");
			rtn = rtn.replaceAll("\t\t", " ");

			return rtn;
		} catch (Exception e) {
			return data;
		}
	}

	public static String removeTag(String data) {
		try {

			String rtn = customSpecialChar(data);
			rtn = convertHtmlCharacter(rtn);
			String strRegEx = "<[^>]*>";
			rtn = rtn.replaceAll(strRegEx, "");
			return rtn.trim();
		} catch (Exception e) {
			return data;
		}
	}

	/**
	 * 111,112,113 형태로 들오온 String을 String[]로 반환
	 *
	 * @param id
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "unchecked"})
	public static ArrayList stringToArray(String id, String divChar) {
		// 문항-평가지 관계 테이블에 입력
		StringTokenizer st = new StringTokenizer(id, divChar);
		String tempID = null;
		ArrayList al = new ArrayList();
		for (int i = 0; st.hasMoreTokens(); i++) {
			tempID = st.nextToken();
			al.add(i, tempID);
		}
		return al;
	}

	/**
	 * ArrayList에 담긴 내용을 111,112,113 형태로 전환.
	 *
	 * @param al
	 * @return
	 */
	public static String arrayToString(String[] arr, String divChar) {
		StringBuffer tempId = new StringBuffer();
		int len = arr.length;
		for (int i = 0; i < len; i++) {
			if (i != 0) {
				tempId.append(divChar);
			}

			tempId.append(arr[i]);
		}
		return tempId.toString();
	}

	public static String clobToString(Clob clob) throws SQLException, IOException {

		if (clob == null) {
			return "";
		}
		StringBuffer strOut = new StringBuffer();
		String str = "";
		BufferedReader br = new BufferedReader(clob.getCharacterStream());
		while ((str = br.readLine()) != null) {
			strOut.append(str);
		}
		return strOut.toString();
	}

	public static int stringToInt(String str) {

		if (str == null) {
			return 0;
		}

		int num = 0;
		try {
			num = Integer.parseInt(str);
		} catch (NumberFormatException e) {
			//ignore
		}

		return num;
	}

	/**
	 * String 형식에 Date 값을 2개 비교한 후 원하는 형식(day, month, year)으로 날짜를 더할 수 있다.
	 *
	 * @param param ChashMap형태 받아오는 데이터
	 * @param standDay 기준날짜
	 * @param compareDay 비교할 날짜
	 * @param targetParamName 적용할 파라미터명
	 * @param stEndType s(start), e(end) 시작날짜인지 끝나는 날짜인지 구분
	 * @param dfType day(Calendar.DATE), month(Calendar.MONTH), year(Calendar.YEAR)
	 * @param  addCount 더할 숫자
	 *
	 */
	public static void dateAdd(CHashMap param, String standDay, String compareDay, String targetParamName,
		String stEndType, String dfType, int addCount) {
		Date standDayDate;
		Date compareDayDate;

		SimpleDateFormat defaultFormat = new SimpleDateFormat("yyyyMMddHHmmss");
		SimpleDateFormat changeFormat = new SimpleDateFormat("yyyyMMdd");

		try {
			standDayDate = defaultFormat.parse(String.valueOf(standDay));
			compareDayDate = defaultFormat.parse(String.valueOf(compareDay));
		} catch (ParseException e) {
			throw new RuntimeException("Failed to parse date: ", e);
		}

		int dateCompare = standDayDate.compareTo(compareDayDate);

		//==========종료일인 경우 더하는 날짜를 스타트 기준으로 변경==========
		if (stEndType.equals("e")) {
			try {
				standDayDate = defaultFormat.parse(String.valueOf(compareDay));
			} catch (ParseException e) {
				throw new RuntimeException("Failed to parse date: ", e);
			}
		}
		//==========종료일인 경우 더하는 날짜를 스타트 기준으로 변경==========

		if (dateCompare >= 0 || param.getString(targetParamName).equals("")) {
			Calendar cal = Calendar.getInstance();
			cal.setTime(standDayDate);

			int calDfType = 0;
			switch (dfType) {
				case "year":
					calDfType = Calendar.YEAR;
					break;
				case "month":
					calDfType = Calendar.MONTH;
					break;
				default:
					calDfType = Calendar.DATE;
					break;
			}

			cal.add(calDfType, addCount);

			String time = DATE_START_TIME;
			if (stEndType.toLowerCase().equals("e")) {
				time = DATE_END_TIME;
			}

			param.put(targetParamName, changeFormat.format(cal.getTime()) + time);
		}

	}

	/**
	 *
	 * <pre>
	 * 날짜데이터를 yyyyMMddHHmmss 스트링형식으로 변환
	 * </pre>
	 * @version       : 1.0
	 * @date          : 2019. 12. 6.
	 * @author        : shkim
	 *
	 * @param _date
	 * @return
	 */
	public static String convertDateToString(String date) {
		return convertDateToString(date, "Y");
	}

	/**
	 *
	 * <pre>
	 * 날짜데이터를 yyyyMMddHHmmss 스트링형식으로 변환
	 * </pre>
	 * @version       : 1.0
	 * @date          : 2019. 12. 5.
	 * @author        : shkim
	 *
	 * @param _date : 날짜데이터
	 * @param _strDateYn : 시작날짜구분 (Y:시작날짜, N:종료날짜)
	 * @return
	 */
	public static String convertDateToString(String date, String strDateYn) {

		date = StringUtils.trimToEmpty(date.replaceAll(" ", "").replaceAll("-", "").replaceAll(":", ""));

		if (date.length() == 8) {
			if (strDateYn.equals("Y")) {
				date += DATE_START_TIME;
			} else {
				date += DATE_END_TIME;
			}
		}
		return date;
	}

	/**
	 *
	 * <pre>
	 * HHMMSS형식의 시작,종료 시간차이를 초로 반환
	 * </pre>
	 * @version       : 1.0
	 * @date          : 2020. 1. 3.
	 * @author        : shkim
	 *
	 * @param strTime : 시작시간문자 (HHMMSS)
	 * @param endTime : 종료시간문자 (HHMMSS)
	 * @return
	 */
	public static String timeDiffToSecString(String strTime, String endTime) {
		try {
			SimpleDateFormat sdf = new SimpleDateFormat("HHmmss", Locale.KOREA);
			Date sDate = sdf.parse(strTime);
			Date eDate = sdf.parse(endTime);

			long timeDiff = eDate.getTime() - sDate.getTime();
			long sec = timeDiff / 1000;

			return String.valueOf(sec);

		} catch (ParseException e) {
			logger.error("오류가 발생했습니다.");
			return "";
		}
	}

	/**
	 *
	 * <pre>
	 * HTMLDocCode에 상응하는 파일에 strHTMLContent를 파일로 쓴다.
	 * </pre>
	 * @version       : 1.0
	 * @date          : 2014. 8. 11.
	 * @author        : eduhelp@futurenuri.com
	 *
	 * @param HTMLDocCode Contants.HTMLDocuments 클래스 내부의 상수들이며, 상수 이름은 각 수정가능한 HTML 페이지의 코드명이며 , 그 값은
	 * 						파일 경로이다.
	 * @param strHTMLContent 파일에 쓸 컨텐츠 문자열.
	 * @return
	 * @throws IOException
	 * @throws ScriptException
	 * @throws ClassNotFoundException
	 */
	public static String writeStringToFile(String path, String htmlContent) {

		try {

			File file = new File(path);

			BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
				new FileOutputStream(file.getAbsoluteFile()), "UTF-8"));

			if (!file.exists()) {
				file.createNewFile();
			}

			bw.write(htmlContent);
			bw.close();

		} catch (IOException e) {
			logger.error("오류가 발생했습니다.");
		}

		return null;

	}

	/**
	 * <pre>
	 * 경로 안에 있는 파일과 폴더를 삭제한다
	 * </pre>
	 * @param path 삭제 경로
	 */
	public static void fileDelete(String path) {
		File folder = new File(path);
		try {
			while (folder.exists()) {
				File[] fList = folder.listFiles(); //파일리스트 얻어오기

				for (int j = 0; j < fList.length; j++) {
					fList[j].delete(); //파일 삭제
					System.out.println("파일이 삭제되었습니다.");
				}

				if (fList.length == 0 && folder.isDirectory()) {
					folder.delete(); //대상폴더 삭제
					System.out.println("폴더가 삭제되었습니다.");
				}
			}
		} catch (Exception ex) {
			ex.getStackTrace();
		}
	}

	//페이지 헬퍼 셋팅 (get method로 호출시)
	public static void setPageHelper(String pagingInfoName, CHashMap param) {
		if (StringUtil.isEmpty(pagingInfoName)) {
			pagingInfoName = "pageinfo";
		}
		param.put("isPaging", param.getBoolean(pagingInfoName + "IsPaging", true));
		param.put("page", param.getInt(pagingInfoName + "Page", 1));
		param.put("rows", param.getInt(pagingInfoName + "Rows", 10));
		param.put("sidx", param.getString(pagingInfoName + "Sidx"));
		setPageHelper(param);
	}

	/**
	 * dto - vo 방식에 맞도록 오버라이딩
	 * @param pageDto
	 */
	public static void setPageHelper(PagingDto pageDto) {
		CHashMap param = new CHashMap();
		param.put("isPaging", pageDto.isPaging()); //param.getBoolean(pagingInfoName+"IsPaging",true)
		param.put("page", pageDto.getPage()); //param.getInt(pagingInfoName+"Page",1)
		param.put("rows", pageDto.getRows());
		param.put("sidx", pageDto.getSidx());
		setPageHelper(param);
	}

	public static void setPageHelper(CHashMap param) {
		int page = 1;
		int rows = 10;

		try {
			if (param.get("page") != null) {
				if (param.get("page") instanceof Long) {
					page = Long.valueOf((Long)param.get("page")).intValue();
				} else if (param.get("page") instanceof Integer) {
					page = (Integer)param.get("page");
				} else {
					page = Integer.parseInt(((String)param.get("page")));
				}
			}
			if (param.get("rows") != null) {
				if (param.get("rows") instanceof Long) {
					rows = Long.valueOf((Long)param.get("rows")).intValue();
				} else if (param.get("rows") instanceof Integer) {
					rows = (Integer)param.get("rows");
				} else {
					rows = Integer.parseInt(((String)param.get("rows")));
				}
			}
		} catch (Exception e) {
			page = 1;
			rows = 10;
		}

		//엑셀 저장인 경우 사용
		if (param.getBoolean("isPaging", true)) {
			PageMethod.startPage(page, rows);
		} else {
			PageMethod.clearPage();
		}

		String sidx = "";
		try {
			if (param.getString("sidx") != null && param.getString("sidx").length() > 0) {
				sidx = CaseFormat.LOWER_CAMEL.to(CaseFormat.UPPER_UNDERSCORE, param.getString("sidx"));
				PageMethod.orderBy(sidx); //정렬
			}
		} catch (Exception e) {
			//ignore
		}
	}

	/**
	 * list, param 체크 공통 method
	 */
	private static final String ERR_EMPTY = "QST-EMPTY";
	private static final String ERR_UNSUPPORTED = "QST-UNSUP";

	public static <T> List<T> requireList(CHashMap param, String key) {
		List<T> list = param.getList(key);
		if (list == null || list.isEmpty()) {
			throw new BusinessException(ERR_EMPTY, key + " 정보가 없습니다.");
		}
		return list;
	}

	public static String requireParam(CHashMap param, String key) {
		String value = param.getString(key);
		if (value == null || value.isEmpty()) {
			throw new BusinessException(ERR_EMPTY, key + " 정보가 없습니다.");
		}
		return value;
	}

	// General-purpose input validation helpers
	public static String requireNonEmptyString(String value, String fieldName) {
		if (value == null || value.isEmpty()) {
			throw new BusinessException("INVALID_INPUT", fieldName + "은(는) 필수입니다.");
		}
		return value;
	}

	public static Integer requireNonNullInteger(Integer value, String fieldName) {
		if (value == null) {
			throw new BusinessException("INVALID_INPUT", fieldName + "은(는) 필수입니다.");
		}
		return value;
	}

	public static Double requireNonNullDouble(Double value, String fieldName) {
		if (value == null) {
			throw new BusinessException("INVALID_INPUT", fieldName + "은(는) 필수입니다.");
		}
		return value;
	}

	public static int requirePositiveInt(int value, String fieldName) {
		if (value <= 0) {
			throw new BusinessException("INVALID_INPUT", "유효하지 않은 " + fieldName + "입니다.");
		}
		return value;
	}

	public static <T> List<T> requireNonEmptyList(List<T> list, String fieldName) {
		if (list == null || list.isEmpty()) {
			throw new BusinessException("INVALID_INPUT", fieldName + "이(가) 비어 있습니다.");
		}
		return list;
	}
}
