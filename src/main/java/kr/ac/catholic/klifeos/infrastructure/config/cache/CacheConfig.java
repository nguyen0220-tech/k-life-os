package kr.ac.catholic.klifeos.infrastructure.config.cache;

import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.cache.CacheManager;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJacksonJsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.data.redis.serializer.RedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

import java.time.Duration;

@Configuration
public class CacheConfig {

    @Primary
    @Bean
    public CacheManager caffeineCacheManager() {
        CaffeineCacheManager cacheManager = new CaffeineCacheManager();
        // 1. Cấu hình MẶC ĐỊNH
        cacheManager.setCaffeine(Caffeine.newBuilder()
                .expireAfterWrite(Duration.ofDays(1))
                .maximumSize(2000));

        for (CaffeineCacheType cacheType : CaffeineCacheType.values()) {
            cacheManager.registerCustomCache(
                    cacheType.getCacheName(),
                    Caffeine.newBuilder()
                            .expireAfterWrite(Duration.ofMinutes(cacheType.getExpireAfterMinutes()))
                            .maximumSize(cacheType.getMaxSize())
                            .build()
            );
        }

        return cacheManager;
    }

    @Bean
    public CacheManager redisCacheManager(RedisConnectionFactory connectionFactory) {
        // Cấu hình mặc định chung cho Redis Cache
        RedisCacheConfiguration defaultConfig = RedisCacheConfiguration.defaultCacheConfig()
                .entryTtl(Duration.ofHours(1))
                .serializeKeysWith(RedisSerializationContext.SerializationPair.fromSerializer(new StringRedisSerializer()))
                .serializeValuesWith(RedisSerializationContext.SerializationPair.fromSerializer(
                        GenericJacksonJsonRedisSerializer.builder().enableUnsafeDefaultTyping().build()));

        RedisCacheManager.RedisCacheManagerBuilder builder = RedisCacheManager.builder(connectionFactory)
                .cacheDefaults(defaultConfig);

        // Áp dụng cấu hình TTL riêng biệt từ Enum RedisCacheType
        for (RedisCacheType cacheType : RedisCacheType.values()) {
            builder.withCacheConfiguration(
                    cacheType.getCacheName(),
                    RedisCacheConfiguration.defaultCacheConfig()
                            .entryTtl(Duration.ofSeconds(cacheType.getExpireAfterSeconds()))
                            .serializeKeysWith(RedisSerializationContext.SerializationPair.fromSerializer(new StringRedisSerializer()))
                            .serializeValuesWith(RedisSerializationContext.SerializationPair.fromSerializer(
                                    GenericJacksonJsonRedisSerializer.builder().enableUnsafeDefaultTyping().build()
                            ))
            );
        }
        return builder.build();

    }

    @Bean
    public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory connectionFactory) {
        // Khởi tạo RedisTemplate với Key là String và Value là Object chung chung
        RedisTemplate<String, Object> template = new RedisTemplate<>();
        // Gắn kết nối đến Redis Server (lấy thông tin host, port từ application.yml)
        template.setConnectionFactory(connectionFactory);

        // Khởi tạo bộ chuyển đổi JSON (Jackson) hỗ trợ lưu vết tên class nhờ enableUnsafeDefaultTyping()
        RedisSerializer<Object> jsonSerializer = GenericJacksonJsonRedisSerializer.builder()
                .enableUnsafeDefaultTyping()
                .build();

        template.setKeySerializer(new StringRedisSerializer());
        template.setHashKeySerializer(new StringRedisSerializer());

        template.setValueSerializer(jsonSerializer);
        template.setHashValueSerializer(jsonSerializer);

        // Kích hoạt các thuộc tính đã cấu hình ở trên vào Bean
        template.afterPropertiesSet();

        return template;
    }
}


/*
StringRedisSerializer:
Dùng cho Key. Giúp các key hiển thị rõ ràng trên Redis GUI (như RedisInsight) dạng auth:find-username:test@gmail.com
 thay vì bị mã hóa thành các ký tự nhị phân khó đọc.

GenericJacksonJsonRedisSerializer:Dùng cho Value. Chuyển đổi Object Java <-> JSON.
 */