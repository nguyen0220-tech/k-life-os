package kr.ac.catholic.klifeos.adapter.out.security;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import kr.ac.catholic.klifeos.core.usecase.auth.port.out.LoginAttemptPort;
import org.springframework.stereotype.Component;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

@Component
public class CaffeineLoginAttemptAdapter implements LoginAttemptPort {

    private final Cache<String, Integer> attemptCache = Caffeine.newBuilder()
            .expireAfterWrite(10, TimeUnit.MINUTES)
            .build();

    public void loginFailed(String key) {
        attemptCache.asMap().compute(
                key,
                (username, count) -> (count == null ? 1 : count + 1));
    }

    public boolean isBlocked(String key) {
        final int MAX_ATTEMPT = 5;
        return Objects.requireNonNull(attemptCache.get(key, k -> 0)) >= MAX_ATTEMPT;
    }

    public void loginSuccess(String key) {
        attemptCache.invalidate(key);
    }
}
