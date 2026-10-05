package kr.ac.catholic.klifeos.core.feature.auth.port.out;

import kr.ac.catholic.klifeos.core.feature.auth.port.in.result.FindUsernameResult;

public interface FindUsernamePort {
    boolean isRecentlyRequested(String email);

    FindUsernameResult getResult(String email);

    void issueVerification(String email, FindUsernameResult result);

    int getFailedAttempts(String email);

    boolean isMaxAttempts(String email);

    void verifySuccess(String keyEmail);

    void verifyFailure(String key);
}
