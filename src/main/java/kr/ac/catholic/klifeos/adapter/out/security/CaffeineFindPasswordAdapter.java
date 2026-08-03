package kr.ac.catholic.klifeos.adapter.out.security;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import kr.ac.catholic.klifeos.core.command.FindPasswordLimit;
import kr.ac.catholic.klifeos.core.result.FindPasswordResult;
import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.usecase.auth.port.out.FindPasswordPort;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.concurrent.TimeUnit;

@Component
public class CaffeineFindPasswordAdapter implements FindPasswordPort {
    private final Cache<String, FindPasswordLimit> limitCache = Caffeine.newBuilder()
            .expireAfterWrite(1, TimeUnit.DAYS)
            .build();

    private final Cache<String, FindPasswordResult> passResult = Caffeine.newBuilder()
            .expireAfterWrite(10, TimeUnit.MINUTES)
            .build();

    private final Cache<String, User> resetPassword = Caffeine.newBuilder()
            .expireAfterWrite(5, TimeUnit.MINUTES)
            .build();


    @Override
    public void issueRateLimit(String username, FindPasswordLimit limit) {
        limitCache.put(username, limit);
    }

    @Override
    public boolean isRecentlyRequested(String username) {
        FindPasswordLimit limit = limitCache.getIfPresent(username);
        if (limit == null) {
            return false;
        }

        LocalDateTime lastIssue = limit.getIssueAt();

        return lastIssue.plusMinutes(3).isAfter(LocalDateTime.now());
    }

    @Override
    public boolean existRateLimit(String username) {
        return limitCache.getIfPresent(username) != null;
    }

    @Override
    public void newRequested(String username) {
        FindPasswordLimit limit = limitCache.getIfPresent(username);

        if (limit != null) {
            int oneDayLimit = limit.getOneDayAttempts();
            oneDayLimit++;
            LocalDateTime newIssueAt = LocalDateTime.now();

            limit.setOneDayAttempts(oneDayLimit);
            limit.setIssueAt(newIssueAt);

            limitCache.put(username, limit);
        }
    }

    @Override
    public int getCurrentAttempts(String username) {
        FindPasswordLimit limit = limitCache.getIfPresent(username);
        return limit != null ? limit.getOneDayAttempts() : 0;
    }

    @Override
    public FindPasswordResult getPasswordResult(String email) {
        return passResult.getIfPresent(email);
    }

    @Override
    public boolean isMaxAttempts(String email) {
        FindPasswordResult result = passResult.getIfPresent(email);
        if (result == null) {
            return false;
        }

        final int MAX_ATTEMPTS = 5;
        int attempts = result.getFailedAttempts();

        return attempts >= MAX_ATTEMPTS;
    }

    @Override
    public void issueResetPassword(String resetToken, User user) {
        resetPassword.put(resetToken, user);
    }

    @Override
    public User getUser(String resetToken) {
        return resetPassword.getIfPresent(resetToken);
    }

    @Override
    public void resetPasswordSuccess(String resetToken) {
        resetPassword.invalidate(resetToken);
    }

    @Override
    public void issueOtp(String email, FindPasswordResult result) {
        passResult.put(email, result);
    }

    @Override
    public void verifyFailed(String email) {
        FindPasswordResult result = passResult.getIfPresent(email);
        if (result == null) {
            return;
        }
        result.setFailedAttempts(result.getFailedAttempts() + 1);
        passResult.put(email, result);
    }

    @Override
    public void verifySuccess(String email) {
        passResult.invalidate(email);
    }

}
