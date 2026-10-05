package kr.ac.catholic.klifeos.adapter.out.security;

import kr.ac.catholic.klifeos.core.feature.auth.port.in.result.FindUsernameResult;
import kr.ac.catholic.klifeos.core.feature.auth.port.out.FindUsernamePort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
@Slf4j
public class RedisFindUsernameAdapter implements FindUsernamePort {
    private final RedisTemplate<String, Object> redisTemplate;

    private static final long TTL_MINUTES = 10;
    private static final int MAX_ATTEMPTS = 5;

    private String buildKey(String email) {
        return RedisKeyPrefix.AUTH_FIND_USERNAME.getPrefix() + email;
    }

    @Override
    public boolean isRecentlyRequested(String email) {
        FindUsernameResult result = getResult(email);
        if (result == null) {
            return false;
        }

        LocalDateTime issuedAt = result.getIssuedAt();
        return LocalDateTime.now().isBefore(issuedAt.plusMinutes(1));
    }

    @Override
    public FindUsernameResult getResult(String email) {
        try {
            return (FindUsernameResult) redisTemplate.opsForValue().get(buildKey(email));
        } catch (Exception e) {
            log.error("Error getting result for email {}", email, e);
            return null;
        }
    }

    @Override
    public void issueVerification(String email, FindUsernameResult result) {
        redisTemplate.opsForValue().set(buildKey(email), result, Duration.ofMinutes(TTL_MINUTES));
    }

    @Override
    public int getFailedAttempts(String email) {
        FindUsernameResult result = getResult(email);
        return result != null ? result.getFailedAttempts() : 0;
    }

    @Override
    public boolean isMaxAttempts(String email) {
        return getFailedAttempts(email) >= MAX_ATTEMPTS;
    }

    @Override
    public void verifySuccess(String keyEmail) {
        redisTemplate.delete(buildKey(keyEmail));
    }

    @Override
    public void verifyFailure(String email) {
        String key = buildKey(email);
        FindUsernameResult result = getResult(email);

        if (result != null) {
            result.verifyFailure();

            redisTemplate.opsForValue().set(key, result, Duration.ofMinutes(TTL_MINUTES));
        }
    }
}
