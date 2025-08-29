package kr.re.kice.adnp.ad.am.comm.util;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/**
 * CHashMap <-> VO 변환 유틸 (존재하는 필드만 매핑)
 */
public class MapVoConverter {

	public static <T> T convert(Map<String, Object> map, Class<T> clazz) {
		try {
			T instance = clazz.getDeclaredConstructor().newInstance();

			for (Field field : clazz.getDeclaredFields()) {
				String fieldName = field.getName();
				if (map.containsKey(fieldName)) {
					field.setAccessible(true);
					Object value = map.get(fieldName);

					// 타입 변환 필요 시 간단 처리 (예: Integer <- String)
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
						// 필요 시 추가 변환 로직 작성
					}

					field.set(instance, value);
				}
			}
			return instance;
		} catch (Exception e) {
			throw new RuntimeException("Map → VO 변환 실패", e);
		}
	}

	public static Map<String, Object> convert(Object vo) {
		Map<String, Object> result = new HashMap<>();
		try {
			Class<?> clazz = vo.getClass();
			for (Field field : clazz.getDeclaredFields()) {
				field.setAccessible(true);
				Object value = field.get(vo);
				result.put(field.getName(), value);
			}
		} catch (Exception e) {
			throw new RuntimeException("VO → Map 변환 실패", e);
		}
		return result;
	}
}
