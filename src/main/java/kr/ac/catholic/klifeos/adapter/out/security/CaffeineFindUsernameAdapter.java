package kr.ac.catholic.klifeos.adapter.out.security;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import kr.ac.catholic.klifeos.core.result.FindUsernameResult;
import kr.ac.catholic.klifeos.core.usecase.auth.port.out.FindUsernamePort;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.concurrent.TimeUnit;

@Component
public class CaffeineFindUsernameAdapter implements FindUsernamePort {
    private final Cache<String, FindUsernameResult> verificationCache = Caffeine.newBuilder()
            .expireAfterWrite(10, TimeUnit.MINUTES)
            .build();

    @Override
    public boolean isRecentlyRequested(String email) {
        FindUsernameResult result = verificationCache.getIfPresent(email);
        if (result == null) {
            return false;
        }

        LocalDateTime issuedAt = result.getIssuedAt();

        return LocalDateTime.now().isBefore(issuedAt.plusMinutes(1));
    }

    @Override
    public FindUsernameResult getResult(String email) {
        return verificationCache.getIfPresent(email);
    }

    @Override
    public void issueVerification(String email, FindUsernameResult result) {
        verificationCache.put(email, result);
    }

    @Override
    public int getFailedAttempts(String email) {
        FindUsernameResult result = verificationCache.getIfPresent(email);
        return result != null ? result.getFailedAttempts() : 0;
    }

    @Override
    public boolean isMaxAttempts(String email) {
        final int MAX_ATTEMPTS = 5;

        FindUsernameResult result = verificationCache.getIfPresent(email);
        if (result == null) {
            return false;
        }

        int attempts = result.getFailedAttempts();

        return attempts >= MAX_ATTEMPTS;
    }

    @Override
    public void verifySuccess(String keyEmail) {
        verificationCache.invalidate(keyEmail);
    }

    @Override
    public void verifyFailure(String key) {
        FindUsernameResult result = verificationCache.getIfPresent(key);
        if (result != null) {
            result.verifyFailure();
            verificationCache.put(key, result); //update
        }
    }
}
