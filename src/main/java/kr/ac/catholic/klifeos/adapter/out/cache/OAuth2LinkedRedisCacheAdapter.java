package kr.ac.catholic.klifeos.adapter.out.cache;

import kr.ac.catholic.klifeos.adapter.out.security.RedisKeyPrefix;
import kr.ac.catholic.klifeos.core.feature.auth.port.out.OAuth2LinkedCachePort;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.dao.DataAccessException;
import org.springframework.data.redis.core.RedisOperations;
import org.springframework.data.redis.core.SessionCallback;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class OAuth2LinkedRedisCacheAdapter implements OAuth2LinkedCachePort {

    private final StringRedisTemplate redisTemplate;

    private static final Duration CACHE_TTL = Duration.ofHours(360);

    private String getCacheKey(Long userId) {
        return RedisKeyPrefix.OAUTH2_LINKED.getPrefix() + userId;
    }

    @Override
    public Map<Long, Boolean> getCachedOauth2sLinked(
            List<Long> userIds
    ) {
        if (userIds == null || userIds.isEmpty()) {
            return Map.of();
        }

        List<String> keys = userIds.stream()
                .map(this::getCacheKey)
                .toList();

        List<String> values = redisTemplate.opsForValue()
                .multiGet(keys);

        Map<Long, Boolean> cacheMap = new HashMap<>();

        if (values == null) {
            return cacheMap;
        }

        for (int i = 0; i < userIds.size(); i++) {
            String value = values.get(i);

            if (value != null) {
                cacheMap.put(
                        userIds.get(i),
                        Boolean.parseBoolean(value)
                );
            }
        }

        return cacheMap;
    }

    @Override
    public void cacheOAuth2s(Map<Long, Boolean> oauth2sToCache) {

        if (oauth2sToCache == null || oauth2sToCache.isEmpty()) {
            return;
        }

        redisTemplate.executePipelined(new SessionCallback<>() {
            @Override
            public <K, V> Object execute(@NonNull RedisOperations<K, V> operations
            ) throws DataAccessException {

                @SuppressWarnings("unchecked")
                RedisOperations<String, String> stringOps =
                        (RedisOperations<String, String>) operations;

                oauth2sToCache.forEach((userId, linked) ->
                        stringOps.opsForValue().set(
                                getCacheKey(userId),
                                String.valueOf(linked),
                                CACHE_TTL
                        )
                );

                return null;
            }
        });
    }
}
