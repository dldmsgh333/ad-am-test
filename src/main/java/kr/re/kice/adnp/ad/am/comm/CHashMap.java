package kr.re.kice.adnp.ad.am.comm;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.sql.Clob;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.text.StringEscapeUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import kr.re.kice.adnp.ad.am.comm.util.CamelUtil;

/**
 * LinkedHashMap 확장: getString, getInt 등 형변환 헬퍼 제공.
 */
public class CHashMap extends LinkedHashMap<String, Object> implements Serializable {

	private static final Logger log = LoggerFactory.getLogger(CHashMap.class);

	private static final long serialVersionUID = 5305818035613567471L;

	private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

	/** JSON 문자열을 담아두는 임시 키 */
	private static final String JSON_KEY = "‡jsonstring";

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public CHashMap() {
		super();
	}

	public CHashMap(Map<? extends String, ? extends Object> map) {
		this(map, false);
	}

	public CHashMap(Map<? extends String, ? extends Object> map, boolean convertJsonStringToMap) {
		super(map);
		if (convertJsonStringToMap) {
			this.convertJsonStringToMap();
		}
	}

	@Override
	public Object remove(Object key) {
		return super.remove(key);
	}

	/** 기본 get(String key)를 호출하기 위해 오버라이드 */
	@Override
	public Object get(Object key) {
		if (key instanceof String) {
			return get((String)key);
		}
		return super.get(key);
	}

	public Object getRemove(Object key) {
		Object obj = super.get(key);
		super.remove(key);
		return obj;
	}

	public Object putNotNull(String key, Object value) {
		if (value != null) {
			return super.put(CamelUtil.convert2CamelCase(key), value);
		}
		return null;
	}

	public CHashMap set(String key, Object value) {
		super.put(CamelUtil.convert2CamelCase(key), value);
		return this;
	}

	@Override
	public Object put(String key, Object value) {
		return super.put(CamelUtil.convert2CamelCase(key), value);
	}

	/** 편의 get(String) */
	public Object get(String key) {
		Object obj = super.get(key);
		if (obj == null) {
			return null;
		}
		if (obj instanceof String[] arr && arr.length == 1) {
			return arr[0];
		}
		return obj;
	}

	/** 배열 반환 (단일값이면 1원소 배열로 반환) */
	public Object[] getArray(String key) {
		Object obj = super.get(key);
		if (obj == null) {
			return null;
		}
		if (obj instanceof Object[]) {
			return (Object[])obj;
		}
		return new Object[] {obj};
	}

	/* -------------------- String -------------------- */

	public String getString(String key) {
		return getString(key, "");
	}

	public String getString(String key, String defaultValue) {
		return getString(key, defaultValue, false);
	}

	public String getString(String key, String defaultValue, boolean put) {
		Object obj = this.get(key);
		if (obj == null) {
			if (put) {
				this.put(key, defaultValue);
			}
			return defaultValue;
		}

		try {
			if (obj instanceof Clob clob) {
				return clobToString(clob);
			}
			if (obj instanceof Timestamp ts) {
				return new SimpleDateFormat("yyyyMMddHHmmss").format(ts);
			}
			if (obj instanceof Date dt) {
				return new SimpleDateFormat("yyyyMMddHHmmss").format(dt);
			}
			return obj.toString();
		} catch (Exception e) {
			log.debug("getString 변환 중 오류(key={}): {}", key, e.getMessage());
			return defaultValue;
		}
	}

	public String[] getStringArray(String key) {
		Object obj = super.get(key);
		if (obj == null) {
			return new String[0];
		}
		if (obj instanceof String[] arr) {
			return arr;
		}
		return new String[] {obj.toString()};
	}

	/* -------------------- int/long/float/double -------------------- */

	public int getInt(String key) {
		return getInt(key, 0);
	}

	public int getInt(String key, int defaultValue) {
		Object obj = this.get(key);
		try {
			return obj == null ? defaultValue : Integer.parseInt(obj.toString());
		} catch (Exception e) {
			return defaultValue;
		}
	}

	public int getIntEx(String key) {
		return Integer.parseInt(this.get(key).toString());
	}

	public int[] getIntArray(String key) {
		Object[] obj = this.getArray(key);
		if (obj == null) {
			return new int[0];
		}
		int[] ret = new int[obj.length];
		for (int i = 0; i < ret.length; i++) {
			try {
				ret[i] = Integer.parseInt(String.valueOf(obj[i]));
			} catch (Exception ignored) {
				return new int[0];
			}
		}
		return ret;
	}

	public int[] getIntArrayEx(String key) {
		Object[] obj = this.getArray(key);
		int[] ret = new int[obj.length];
		for (int i = 0; i < ret.length; i++) {
			ret[i] = Integer.parseInt(String.valueOf(obj[i]));
		}
		return ret;
	}

	public long getLong(String key) {
		return getLong(key, 0L);
	}

	public long getLong(String key, long defaultValue) {
		Object obj = this.get(key);
		try {
			return obj == null ? defaultValue : Long.parseLong(obj.toString());
		} catch (Exception e) {
			return defaultValue;
		}
	}

	public long getLongEx(String key) {
		return Long.parseLong(this.get(key).toString());
	}

	public long[] getLongArray(String key) {
		Object[] obj = this.getArray(key);
		if (obj == null) {
			return new long[0];
		}
		long[] ret = new long[obj.length];
		for (int i = 0; i < ret.length; i++) {
			try {
				ret[i] = Long.parseLong(String.valueOf(obj[i]));
			} catch (Exception ignored) {
				return new long[0];
			}
		}
		return ret;
	}

	public long[] getLongArrayEx(String key) {
		Object[] obj = this.getArray(key);
		long[] ret = new long[obj.length];
		for (int i = 0; i < ret.length; i++) {
			ret[i] = Long.parseLong(String.valueOf(obj[i]));
		}
		return ret;
	}

	public float getFloat(String key) {
		return getFloat(key, 0f);
	}

	public float getFloat(String key, float defaultValue) {
		Object obj = this.get(key);
		try {
			return obj == null ? defaultValue : Float.parseFloat(obj.toString());
		} catch (Exception e) {
			return defaultValue;
		}
	}

	public float getFloatEx(String key) {
		return Float.parseFloat(this.get(key).toString());
	}

	public float[] getFloatArray(String key) {
		Object[] obj = this.getArray(key);
		if (obj == null) {
			return new float[0];
		}
		float[] ret = new float[obj.length];
		for (int i = 0; i < ret.length; i++) {
			try {
				ret[i] = Float.parseFloat(String.valueOf(obj[i]));
			} catch (Exception ignored) {
				return new float[0];
			}
		}
		return ret;
	}

	public float[] getFloatArrayEx(String key) {
		Object[] obj = this.getArray(key);
		float[] ret = new float[obj.length];
		for (int i = 0; i < ret.length; i++) {
			ret[i] = Float.parseFloat(String.valueOf(obj[i]));
		}
		return ret;
	}

	public double getDouble(String key) {
		return getDouble(key, 0d);
	}

	public double getDouble(String key, double defaultValue) {
		Object obj = this.get(key);
		try {
			return obj == null ? defaultValue : Double.parseDouble(obj.toString());
		} catch (Exception e) {
			return defaultValue;
		}
	}

	public double getDoubleEx(String key) {
		return Double.parseDouble(this.get(key).toString());
	}

	public double[] getDoubleArray(String key) {
		Object[] obj = this.getArray(key);
		if (obj == null) {
			return new double[0];
		}
		double[] ret = new double[obj.length];
		for (int i = 0; i < ret.length; i++) {
			try {
				ret[i] = Double.parseDouble(String.valueOf(obj[i]));
			} catch (Exception ignored) {
				return new double[0];
			}
		}
		return ret;
	}

	public double[] getDoubleArrayEx(String key) {
		Object[] obj = this.getArray(key);
		double[] ret = new double[obj.length];
		for (int i = 0; i < ret.length; i++) {
			ret[i] = Double.parseDouble(String.valueOf(obj[i]));
		}
		return ret;
	}

	/* -------------------- boolean -------------------- */

	protected boolean parseBoolean(Object obj) {
		String str = String.valueOf(obj);
		if ("Y".equalsIgnoreCase(str)) {
			return true;
		}
		if ("N".equalsIgnoreCase(str)) {
			return false;
		}
		if (obj instanceof Number) {
			return Integer.parseInt(str) == 1;
		}
		return Boolean.parseBoolean(str);
	}

	public boolean getBoolean(String key) {
		return getBoolean(key, false);
	}

	public boolean getBoolean(String key, boolean defaultValue) {
		try {
			return getBooleanEx(key);
		} catch (Exception e) {
			return defaultValue;
		}
	}

	public boolean getBooleanEx(String key) {
		return parseBoolean(this.get(key));
	}

	public boolean[] getBooleanArray(String key) {
		Object[] obj = this.getArray(key);
		if (obj == null) {
			return new boolean[0];
		}
		boolean[] ret = new boolean[obj.length];
		for (int i = 0; i < ret.length; i++) {
			try {
				ret[i] = parseBoolean(obj[i]);
			} catch (Exception ignored) {
				return new boolean[0];
			}
		}
		return ret;
	}

	public boolean[] getBooleanArrayEx(String key) {
		Object[] obj = this.getArray(key);
		boolean[] ret = new boolean[obj.length];
		for (int i = 0; i < ret.length; i++) {
			ret[i] = parseBoolean(obj[i]);
		}
		return ret;
	}

	/* -------------------- Date -------------------- */

	public Date getDate(String key) {
		return getDate(key, "yyyy-MM-dd HH:mm:ss.SSS");
	}

	public Date getDate(String key, String parsingFormat) {
		Object obj = this.get(key);
		if (obj == null) {
			return null;
		}
		try {
			String fmt = (parsingFormat == null || parsingFormat.isBlank())
				? "yyyy-MM-dd HH:mm:ss.SSS" : parsingFormat;
			String str = obj.toString();
			if (str.length() == 14) {
				fmt = "yyyyMMddHHmmss"; // yyyyMMddHHmmss
			}
			return new SimpleDateFormat(fmt).parse(str);
		} catch (Exception e) {
			return null;
		}
	}

	public Date getDateEx(String key, String parsingFormat) throws ParseException {
		Object obj = this.get(key);
		return new SimpleDateFormat(parsingFormat).parse(String.valueOf(obj));
	}

	public Date[] getDateArray(String key, String parsingFormat) {
		Object[] obj = this.getArray(key);
		if (obj == null) {
			return new Date[0];
		}
		try {
			Date[] ret = new Date[obj.length];
			for (int i = 0; i < ret.length; i++) {
				ret[i] = new SimpleDateFormat(parsingFormat).parse(String.valueOf(obj[i]));
			}
			return ret;
		} catch (Exception e) {
			return new Date[0];
		}
	}

	public Date[] getDateArrayEx(String key, String parsingFormat) throws ParseException {
		Object[] obj = this.getArray(key);
		Date[] ret = new Date[obj.length];
		for (int i = 0; i < ret.length; i++) {
			ret[i] = new SimpleDateFormat(parsingFormat).parse(String.valueOf(obj[i]));
		}
		return ret;
	}

	public String getDateString(String key) {
		return getDateString(key, "yyyy-MM-dd HH:mm:ss");
	}

	public String getDateString(String key, String dateFormat) {
		return getDateString(key, dateFormat, "yyyy-MM-dd HH:mm:ss.SSS");
	}

	public String getDateString(String key, String dateFormat, String parsingFormat) {
		Object obj = this.get(key);
		if (obj == null) {
			return "";
		}
		try {
			String df = (dateFormat == null || dateFormat.isBlank())
				? "yyyy-MM-dd HH:mm:ss" : dateFormat;
			String pf = (parsingFormat == null || parsingFormat.isBlank())
				? "yyyy-MM-dd HH:mm:ss.SSS" : parsingFormat;
			Date parsed = new SimpleDateFormat(pf).parse(String.valueOf(obj));
			if ("timestamp".equalsIgnoreCase(df)) {
				return String.valueOf(parsed.getTime());
			}
			return new SimpleDateFormat(df).format(parsed);
		} catch (Exception e) {
			return "";
		}
	}

	/* -------------------- List / Map -------------------- */

	@SuppressWarnings("unchecked")
	public <E> List<E> getList(String key) {
		Object obj = super.get(key);
		if (obj == null) {
			return null;
		}
		return (List<E>)obj;
	}

	public <E> List<E> getList(String key, List<E> defaultValue) {
		return getList(key, defaultValue, false);
	}

	public <E> List<E> getList(String key, List<E> defaultValue, boolean put) {
		List<E> list = getList(key);
		list = (list == null) ? defaultValue : list;
		if (put) {
			this.put(key, list);
		}
		return list;
	}

	@SuppressWarnings("unchecked")
	public Map<String, Object> getMap(String key) {
		Object obj = this.get(key);
		if (obj == null) {
			return null;
		}
		return (Map<String, Object>)obj;
	}

	public Map<String, Object> getMap(String key, Map<String, Object> defaultValue) {
		Map<String, Object> map = this.getMap(key);
		return (map == null) ? defaultValue : map;
	}

	@SuppressWarnings("unchecked")
	public CHashMap getCHashMap(String key) {
		Object obj = this.get(key);
		if (obj == null) {
			return null;
		}
		if (obj instanceof CHashMap ch) {
			return ch;
		}
		if (obj instanceof Map<?, ?> m) {
			return new CHashMap((Map<? extends String, ? extends Object>)m);
		}
		return null;
	}

	public CHashMap getCHashMap(String key, CHashMap defaultValue) {
		return getCHashMap(key, defaultValue, false);
	}

	@SuppressWarnings("unchecked")
	public CHashMap getCHashMap(String key, CHashMap defaultValue, boolean put) {
		Object obj = this.get(key);
		if (obj instanceof CHashMap ch) {
			return ch;
		}
		if (obj instanceof Map<?, ?> m) {
			return new CHashMap((Map<? extends String, ? extends Object>)m);
		}
		if (defaultValue != null && put) {
			this.put(key, defaultValue);
		}
		return defaultValue;
	}

	/* -------------------- static helpers -------------------- */

	@SuppressWarnings("unchecked")
	public static CHashMap getCHashMap(Object paramsObj) {
		return getCHashMap(paramsObj, null);
	}

	@SuppressWarnings("unchecked")
	public static CHashMap getCHashMap(Object paramsObj, CHashMap defaultValue) {
		if (paramsObj instanceof CHashMap ch) {
			return ch;
		}
		if (paramsObj instanceof Map<?, ?> m) {
			return new CHashMap((Map<String, Object>)m);
		}
		return defaultValue;
	}

	public static boolean containsKey(Object param, String key) {
		if (!(param instanceof Map<?, ?> map)) {
			return false;
		}
		return map.containsKey(key);
	}

	public static boolean containsKeyValue(Object param, String key, String value) {
		return containsKeyValue(param, key, value, true);
	}

	public static boolean containsKeyValue(Object param, String key, String value, boolean ignoreCase) {
		if (!containsKey(param, key)) {
			return false;
		}
		Object val = ((Map<?, ?>)param).get(key);
		if (val == null) {
			return value == null;
		}
		return ignoreCase ? value.equalsIgnoreCase(val.toString()) : value.equals(val);
	}

	public String[] getKeys() {
		return this.keySet().toArray(new String[0]);
	}

	@Override
	public CHashMap clone() {
		return new CHashMap(this);
	}

	/** "[a, b, c]" 또는 "a, b, c" → List<String> */
	public List<String> getListString(String param) {
		String raw = getString(param, "");
		String body = (raw.startsWith("[") && raw.endsWith("]")) ? raw.substring(1, raw.length() - 1) : raw;
		if (body.isBlank()) {
			return new ArrayList<>();
		}
		// 공백 이후 콤마 기준 분리
		return Arrays.stream(body.split(","))
			.map(String::trim)
			.filter(s -> !s.isEmpty())
			.toList();
	}

	/** JSON_KEY(‡jsonstring)에 있는 JSON 문자열을 맵으로 병합 */
	public void convertJsonStringToMap() {
		if (!this.containsKey(JSON_KEY)) {
			return;
		}
		try {
			String json = StringEscapeUtils.unescapeHtml4(this.getString(JSON_KEY));
			Map<String, Object> jsonMap = OBJECT_MAPPER.readValue(json, new TypeReference<Map<String, Object>>() {
				//ignore
			});
			this.putAll(jsonMap);
		} catch (com.fasterxml.jackson.core.JsonParseException e) {
			log.error("ERROR: JSON 파싱 실패(형식 오류).");
		} catch (com.fasterxml.jackson.databind.JsonMappingException e) {
			log.error("ERROR: JSON-객체 매핑 실패.");
		} catch (IOException e) {
			log.error("ERROR: JSON 처리 중 IO 오류.");
		} finally {
			this.remove(JSON_KEY);
		}
	}

	public String toJsonString() throws JsonProcessingException {
		return OBJECT_MAPPER.writeValueAsString(this);
	}

	public String toJsonString(String defaultValue) {
		try {
			return toJsonString();
		} catch (JsonProcessingException e) {
			log.error("ERROR: 비정상적인 JSON 데이터 형태입니다.");
			return defaultValue;
		}
	}

	public static String clobToString(Clob clob) throws SQLException, IOException {
		if (clob == null) {
			return "";
		}
		StringBuilder out = new StringBuilder();
		try (BufferedReader br = new BufferedReader(clob.getCharacterStream())) {
			String line;
			while ((line = br.readLine()) != null) {
				out.append(line);
			}
		}
		return out.toString();
	}

	/**
	 * Map → VO 자동 변환
	 * @param clazz 변환할 VO 클래스
	 * @param <T>   제네릭 타입
	 * @return      VO 인스턴스
	 */
	public <T> T toVo(Class<T> clazz) {
		try {
			T instance = clazz.getDeclaredConstructor().newInstance();

			for (Field field : clazz.getDeclaredFields()) {
				String fieldName = field.getName();
				if (this.containsKey(fieldName)) {
					field.setAccessible(true);
					Object value = this.get(fieldName);

					// 타입 변환 처리
					if (value != null && !field.getType().isAssignableFrom(value.getClass())) {
						if (field.getType() == Integer.class || field.getType() == int.class) {
							value = Integer.parseInt(value.toString());
						} else if (field.getType() == Long.class || field.getType() == long.class) {
							value = Long.parseLong(value.toString());
						} else if (field.getType() == Double.class || field.getType() == double.class) {
							value = Double.parseDouble(value.toString());
						} else if (field.getType() == Boolean.class || field.getType() == boolean.class) {
							value = Boolean.parseBoolean(value.toString());
						}
						// 필요하면 Timestamp, LocalDateTime 등 추가 변환 로직 작성
					}

					field.set(instance, value);
				}
			}
			return instance;
		} catch (Exception e) {
			throw new RuntimeException("CHashMap → VO 변환 실패", e);
		}
	}
}
