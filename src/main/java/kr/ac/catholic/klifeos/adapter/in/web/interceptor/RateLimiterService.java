package kr.ac.catholic.klifeos.adapter.in.web.interceptor;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class RateLimiterService {
    private final StringRedisTemplate redisTemplate;

    public RateLimiterService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public boolean isAllowed(String key, int limit, int periodSeconds) {
        Long currentRequest = redisTemplate.opsForValue().increment(key);

        if (currentRequest != null && currentRequest == 1) {
            redisTemplate.expire(key, Duration.ofSeconds(periodSeconds));
        }

        return currentRequest != null && currentRequest <= limit;
    }
}
