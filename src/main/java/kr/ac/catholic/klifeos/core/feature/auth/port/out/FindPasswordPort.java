package kr.ac.catholic.klifeos.core.feature.auth.port.out;

import kr.ac.catholic.klifeos.core.feature.auth.port.in.command.FindPasswordLimit;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.result.FindPasswordResult;
import kr.ac.catholic.klifeos.core.domain.User;

public interface FindPasswordPort {
    void issueRateLimit(String username, FindPasswordLimit limit);

    boolean isRecentlyRequested(String username);

    boolean existRateLimit(String username);

    void newRequested(String username);

    void issueOtp(String email, FindPasswordResult result);

    void verifyFailed(String email);

    void verifySuccess(String email);

    int getCurrentAttempts(String username);

    FindPasswordResult getPasswordResult(String email);

    boolean isMaxAttempts(String email);

    void issueResetPassword(String resetToken, User user);

    User getUser(String resetToken);

    void resetPasswordSuccess(String resetToken);
}
