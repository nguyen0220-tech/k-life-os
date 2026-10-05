package kr.ac.catholic.klifeos.adapter.out.security;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import kr.ac.catholic.klifeos.core.feature.auth.port.out.LoginAttemptPort;
import org.springframework.stereotype.Component;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

@Component
public class CaffeineLoginAttemptAdapter implements LoginAttemptPort {

    private static final int CACHE_EXPIRATION_MINUTES = 10;
    private static final int MAX_LOGIN_ATTEMPTS = 5;

    private final Cache<String, Integer> attemptCache = Caffeine.newBuilder()
            .expireAfterWrite(CACHE_EXPIRATION_MINUTES, TimeUnit.MINUTES)
            .build();

    @Override
    public void loginFailed(String key) {
        attemptCache.asMap().compute(
                key,
                (username, count) -> count == null ? 1 : count + 1
        );
    }

    @Override
    public boolean isBlocked(String key) {
        return Objects.requireNonNull(
                attemptCache.get(key, k -> 0)
        ) >= MAX_LOGIN_ATTEMPTS;
    }

    @Override
    public void loginSuccess(String key) {
        attemptCache.invalidate(key);
    }
}