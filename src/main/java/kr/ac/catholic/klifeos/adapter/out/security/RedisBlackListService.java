package kr.ac.catholic.klifeos.adapter.out.security;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;

@Component
@RequiredArgsConstructor
public class RedisBlackListService {
    private final RedisTemplate<String, Object> redisTemplate;
    private static final long MAX_TOKEN_VALIDITY_HOURS = 24;

    private String buildKey(Long userId) {
        return RedisKeyPrefix.BLACK_LIST.getPrefix() + userId;
    }

    public void addToBlacklist(Long userId) {
        String key = buildKey(userId);
        redisTemplate.opsForValue().set(key, "BLOCKED", Duration.ofHours(MAX_TOKEN_VALIDITY_HOURS));
    }

    public boolean isBlacklisted(Long userId) {
        return Boolean.TRUE.equals(redisTemplate.hasKey(buildKey(userId)));
    }

    public void removeFromBlacklist(Long userId) {
        String key = buildKey(userId);
        redisTemplate.delete(key);
    }
}
