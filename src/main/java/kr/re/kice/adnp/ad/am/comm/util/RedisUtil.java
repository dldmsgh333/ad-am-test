package kr.re.kice.adnp.ad.am.comm.util;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.BoundSetOperations;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Component;

import kr.re.kice.adnp.ad.am.config.TenantContext;

@Component
public class RedisUtil {

	@SuppressWarnings("rawtypes")
	@Autowired
	private RedisTemplate redisTemplate;

	@Value("${spring.data.redis.namespace}")
	private String redisNamespace;

	/**
	 * Integer, String
	 *
	 * @param key
	 * @param value
	 */
	@SuppressWarnings("unchecked")
	public <T> void setCacheObject(final String key, final T value) {
		redisTemplate.opsForValue().set(redisNamespace + ":" + TenantContext.getCurrentTenant() + ":" + key, value);
	}

	/**
	 * Integer, String
	 *
	 * @param key
	 * @param value
	 * @param timeout
	 * @param timeUnit
	 */
	@SuppressWarnings("unchecked")
	public <T> void setCacheObject(final String key, final T value, final Integer timeout, final TimeUnit timeUnit) {
		redisTemplate.opsForValue().set(redisNamespace + ":" + TenantContext.getCurrentTenant() + ":" + key, value,
			timeout, timeUnit);
	}

	@SuppressWarnings("unchecked")
	public <T> void setCacheString(final String key, final String value, final Integer timeout,
		final TimeUnit timeUnit) {
		redisTemplate.opsForValue().set(redisNamespace + ":" + TenantContext.getCurrentTenant() + ":" + key, value,
			timeout, timeUnit);
	}

	/**
	 *
	 *
	 * @param key     Redis
	 * @param timeout
	 * @return true=    ；false=
	 */
	public boolean expire(final String key, final long timeout) {
		return expire(redisNamespace + ":" + TenantContext.getCurrentTenant() + ":" + key, timeout, TimeUnit.SECONDS);
	}

	/**
	 *
	 *
	 * @param key     Redis
	 * @param timeout
	 * @param unit
	 * @return true=    ；false=
	 */
	@SuppressWarnings("unchecked")
	public boolean expire(final String key, final long timeout, final TimeUnit unit) {
		if (StringUtils.isNotEmpty(key)) {
			return redisTemplate.expire(
				redisNamespace + ":" + TenantContext.getCurrentTenant() + ":" + key, timeout, unit);
		} else {
			return false;
		}
	}

	/**
	 *          。
	 *
	 * @param key
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public <T> T getCacheObject(final String key) {
		ValueOperations<String, T> operation = redisTemplate.opsForValue();
		return operation.get(redisNamespace + ":" + TenantContext.getCurrentTenant() + ":" + key);
	}

	/**
	 *
	 *
	 * @param key
	 */
	@SuppressWarnings("unchecked")
	public boolean deleteObject(final String key) {
		if (StringUtils.isNotEmpty(key)) {
			return redisTemplate.delete(redisNamespace + ":" + TenantContext.getCurrentTenant() + ":" + key);
		} else {
			return false;
		}
	}

	/**
	 *
	 *
	 * @param collection
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "unchecked"})
	public long deleteObject(final Collection collection) {
		if (collection != null && collection.size() > 0) {
			return redisTemplate.delete(collection);
		} else {
			return 0;
		}
	}

	/**
	 *   List
	 *
	 * @param key
	 * @param dataList     List
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public <T> long setCacheList(final String key, final List<T> dataList) {
		Long count = redisTemplate.opsForList()
			.rightPushAll(redisNamespace + ":" + TenantContext.getCurrentTenant() + ":" + key, dataList);
		return count == null ? 0 : count;
	}

	/**
	 *      list
	 *
	 * @param key
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public <T> List<T> getCacheList(final String key) {
		return redisTemplate.opsForList().range(redisNamespace + ":" + TenantContext.getCurrentTenant() + ":" + key, 0,
			-1);
	}

	/**
	 *   Set
	 *
	 * @param key
	 * @param dataSet
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public <T> BoundSetOperations<String, T> setCacheSet(final String key, final Set<T> dataSet) {
		BoundSetOperations<String, T> setOperation = redisTemplate
			.boundSetOps(redisNamespace + ":" + TenantContext.getCurrentTenant() + ":" + key);
		Iterator<T> it = dataSet.iterator();
		while (it.hasNext()) {
			setOperation.add(it.next());
		}
		return setOperation;
	}

	/**
	 *      set
	 *
	 * @param key
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public <T> Set<T> getCacheSet(final String key) {
		return redisTemplate.opsForSet().members(redisNamespace + ":" + TenantContext.getCurrentTenant() + ":" + key);
	}

	/**
	 *   Map
	 *
	 * @param key
	 * @param dataMap
	 */
	@SuppressWarnings("unchecked")
	public <T> void setCacheMap(final String key, final Map<String, T> dataMap) {
		if (dataMap != null) {
			redisTemplate.opsForHash().putAll(redisNamespace + ":" + TenantContext.getCurrentTenant() + ":" + key,
				dataMap);
		}
	}

	/**
	 *      Map
	 *
	 * @param key
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public <T> Map<String, T> getCacheMap(final String key) {
		return redisTemplate.opsForHash().entries(redisNamespace + ":" + TenantContext.getCurrentTenant() + ":" + key);
	}

	/**
	 *  Hash
	 *
	 * @param key   Redis
	 * @param hKey  Hash
	 * @param value
	 */
	@SuppressWarnings("unchecked")
	public <T> void setCacheMapValue(final String key, final String hKey, final T value) {
		redisTemplate.opsForHash().put(redisNamespace + ":" + TenantContext.getCurrentTenant() + ":" + key, hKey,
			value);
	}

	/**
	 *   Hash
	 *
	 * @param key  Redis
	 * @param hKey Hash
	 * @return Hash
	 */
	@SuppressWarnings("unchecked")
	public <T> T getCacheMapValue(final String key, final String hKey) {
		HashOperations<String, String, T> opsForHash = redisTemplate.opsForHash();
		return opsForHash.get(redisNamespace + ":" + TenantContext.getCurrentTenant() + ":" + key, hKey);
	}

	/**
	 *     Hash
	 *
	 * @param key   Redis
	 * @param hKeys Hash
	 * @return Hash
	 */
	@SuppressWarnings("unchecked")
	public <T> List<T> getMultiCacheMapValue(final String key, final Collection<Object> hKeys) {
		return redisTemplate.opsForHash().multiGet(redisNamespace + ":" + TenantContext.getCurrentTenant() + ":" + key,
			hKeys);
	}

	/**
	 *
	 *
	 * @param pattern
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public Collection<String> keys(final String pattern) {
		return redisTemplate.keys(redisNamespace + ":" + pattern);
	}

}
