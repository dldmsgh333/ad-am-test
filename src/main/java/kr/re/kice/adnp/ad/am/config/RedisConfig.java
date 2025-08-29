//package kr.re.kice.adnp.ad.am.config;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//// pom.xml에 spring-data-redis, lettuce 의존성 추가 후 사용
//import org.springframework.data.redis.connection.RedisConnectionFactory;
//import org.springframework.data.redis.connection.RedisStandaloneConfiguration;
//import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
//import org.springframework.data.redis.core.RedisTemplate;
//import org.springframework.data.redis.serializer.StringRedisSerializer;
//
//@Configuration
//public class RedisConfig {
//
//    @Value("${spring.data.redis.host}")
//    private String host;
//
//    @Value("${spring.data.redis.port}")
//    private int port;
//
//    /**
//     * RedisConnectionFactory 설정
//     */
//    @Bean
//    public RedisConnectionFactory redisConnectionFactory() {
//        // 단일 노드 Redis 구성
//        RedisStandaloneConfiguration config =
//            new RedisStandaloneConfiguration(host, port);
//
//        LettuceConnectionFactory factory = new LettuceConnectionFactory(config);
//        // LettuceConnectionFactory 초기화
//        factory.afterPropertiesSet();
//        return factory;
//    }
//
//    /**
//     * RedisTemplate 설정
//     * - key, value 모두 String으로 저장하는 예제
//     * - 필요에 따라 Jackson2JsonRedisSerializer 등을 사용해 Object 저장도 가능
//     */
//    @Bean(name = "redisTemplate")
//    public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory factory) {
//        RedisTemplate<String, Object> template = new RedisTemplate<>();
//        template.setConnectionFactory(factory);
//
//        // 키와 해시 키를 String으로 직렬화
//        StringRedisSerializer stringSerializer = new StringRedisSerializer();
//        template.setKeySerializer(stringSerializer);
//        template.setHashKeySerializer(stringSerializer);
//
//        // 값과 해시 값은 기본(Java 직렬화) 사용 혹은 JSON 직렬화로 교체 가능
//        // template.setValueSerializer(new Jackson2JsonRedisSerializer<>(MyDto.class));
//
//        // 필수 초기화 호출
//        template.afterPropertiesSet();
//        return template;
//    }
//
//    /*
//     * 사용 예제 (Service 또는 Component 안에서):
//     *
//     * @Service
//     * public class SampleService {
//     *
//     *     // 자동 주입 받거나 생성자 주입
//     *     @Autowired
//     *     private RedisTemplate<String, Object> redisTemplate;
//     *
//     *     public void saveToRedis(String key, Object value) {
//     *         // 단순 String-Object 저장
//     *         redisTemplate.opsForValue().set(key, value);
//     *     }
//     *
//     *     public Object getFromRedis(String key) {
//     *         return redisTemplate.opsForValue().get(key);
//     *     }
//     *
//     *     public void deleteFromRedis(String key) {
//     *         redisTemplate.delete(key);
//     *     }
//     * }
//     *
//     * 예시 호출:
//     * sampleService.saveToRedis("user:123", userDto);
//     * UserDto dto = (UserDto) sampleService.getFromRedis("user:123");
//     */
//}
