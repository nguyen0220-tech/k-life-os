package kr.ac.catholic.klifeos.infrastructure.config.cache;

import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.cache.Cache;
import org.springframework.cache.annotation.CachingConfigurer;
import org.springframework.cache.interceptor.CacheErrorHandler;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
public class CacheExceptionConfig implements CachingConfigurer {
    @Override
    public CacheErrorHandler errorHandler() {
        return new CacheErrorHandler() {
            @Override
            public void handleCacheGetError(@NonNull RuntimeException exception, @NonNull Cache cache, @NonNull Object key) {
                log.warn(" [Redis Down] Không thể ĐỌC cache '{}'. Tự động chuyển hướng gọi Database! Chi tiết: {}",
                        cache.getName(), exception.getMessage());
                // KHÔNG throw exception ở đây -> Spring sẽ đi tiếp vào hàm (gọi DB)
            }

            @Override
            public void handleCachePutError(@NonNull RuntimeException exception, @NonNull Cache cache, @NonNull Object key, Object value) {
                log.warn(" [Redis Down] Không thể GHI cache '{}'. Bỏ qua lưu cache!", cache.getName());
            }

            @Override
            public void handleCacheEvictError(@NonNull RuntimeException exception, @NonNull Cache cache, @NonNull Object key) {
                log.warn(" [Redis Down] Không thể XÓA cache '{}'.", cache.getName());
            }

            @Override
            public void handleCacheClearError(@NonNull RuntimeException exception, @NonNull Cache cache) {
                log.warn(" [Redis Down] Không thể CLEAR cache '{}'.", cache.getName());
            }
        };
    }
}
