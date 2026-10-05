package kr.ac.catholic.klifeos.adapter.out.security;

import kr.ac.catholic.klifeos.core.feature.auth.port.in.command.FindPasswordLimit;
import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.result.FindPasswordResult;
import kr.ac.catholic.klifeos.core.feature.auth.port.out.FindPasswordPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.concurrent.TimeUnit;

@Component
@RequiredArgsConstructor
@Slf4j
public class RedisFindPasswordAdapter implements FindPasswordPort {
    private final RedisTemplate<String, Object> redisTemplate;

    private static final int TTL_ONE_DAY = 1;
    private static final long TTL_MINUTES = 10;
    private static final int MAX_ATTEMPTS = 5;
    private static final int RESET_PASS_TTL = 5;

    private String buildLimitKey(String username) {
        return RedisKeyPrefix.AUTH_FIND_PASSWORD.getPrefix() + "limit:" + username;
    }

    private String buildResultKey(String email) {
        return RedisKeyPrefix.AUTH_FIND_PASSWORD.getPrefix() + "otp:" + email;
    }

    private String buildResetKey(String resetToken) {
        return RedisKeyPrefix.AUTH_FIND_PASSWORD.getPrefix() + "reset:" + resetToken;
    }

    @Override
    public void issueRateLimit(String username, FindPasswordLimit limit) {
        redisTemplate.opsForValue().set(buildLimitKey(username), limit, Duration.ofDays(TTL_ONE_DAY));
    }

    @Override
    public boolean isRecentlyRequested(String username) {
        try {
            FindPasswordLimit limit = (FindPasswordLimit) redisTemplate.opsForValue().get(buildLimitKey(username));
            if (limit == null) return false;

            LocalDateTime lastIssue = limit.getIssueAt();
            return lastIssue.plusMinutes(3).isAfter(LocalDateTime.now());
        } catch (Exception e) {
            log.error("Error getting result for email {}", username, e);
        }
        return false;
    }

    @Override
    public boolean existRateLimit(String username) {
        return Boolean.TRUE.equals(redisTemplate.hasKey(buildLimitKey(username)));
    }

    @Override
    public void newRequested(String username) {
        String key = buildLimitKey(username);
        FindPasswordLimit limit = (FindPasswordLimit) redisTemplate.opsForValue().get(key);

        if (limit != null) {
            // Lấy TTL bằng SECONDS để tránh sai số
            Long ttlSeconds = redisTemplate.getExpire(key, TimeUnit.SECONDS);

            limit.setOneDayAttempts(limit.getOneDayAttempts() + 1);
            limit.setIssueAt(LocalDateTime.now());

            if (ttlSeconds != null && ttlSeconds > 0) {
                redisTemplate.opsForValue().set(key, limit, Duration.ofSeconds(ttlSeconds));
            } else {
                redisTemplate.opsForValue().set(key, limit, Duration.ofDays(TTL_ONE_DAY));
            }
        }
    }

    @Override
    public void issueOtp(String email, FindPasswordResult result) {
        redisTemplate.opsForValue().set(buildResultKey(email), result, Duration.ofMinutes(TTL_MINUTES));
    }

    @Override
    public void verifyFailed(String email) {
        String key = buildResultKey(email);
        FindPasswordResult result = (FindPasswordResult) redisTemplate.opsForValue().get(key);

        if (result == null) return;

        Long ttlSeconds = redisTemplate.getExpire(key, TimeUnit.SECONDS);
        result.setFailedAttempts(result.getFailedAttempts() + 1);

        if (ttlSeconds != null && ttlSeconds > 0) {
            redisTemplate.opsForValue().set(key, result, Duration.ofSeconds(ttlSeconds));
        }
    }

    @Override
    public void verifySuccess(String email) {
        redisTemplate.delete(buildResultKey(email));
    }

    @Override
    public int getCurrentAttempts(String username) {
        try {
            FindPasswordLimit limit = (FindPasswordLimit) redisTemplate.opsForValue().get(buildLimitKey(username));
            return limit != null ? limit.getOneDayAttempts() : 0;
        } catch (Exception e) {
            log.error("Redis down", e);
            return 0; // Fallback
        }
    }

    @Override
    public FindPasswordResult getPasswordResult(String email) {
        return (FindPasswordResult) redisTemplate.opsForValue().get(buildResultKey(email));
    }

    @Override
    public boolean isMaxAttempts(String email) {
        FindPasswordResult result = (FindPasswordResult) redisTemplate.opsForValue().get(buildResultKey(email));
        return result != null && result.getFailedAttempts() >= MAX_ATTEMPTS;
    }

    @Override
    public void issueResetPassword(String resetToken, User user) {
        redisTemplate.opsForValue().set(buildResetKey(resetToken), user, Duration.ofMinutes(RESET_PASS_TTL));
    }

    @Override
    public User getUser(String resetToken) {
        return (User) redisTemplate.opsForValue().get(buildResetKey(resetToken));
    }

    @Override
    public void resetPasswordSuccess(String resetToken) {
        redisTemplate.delete(buildResetKey(resetToken));
    }
}
