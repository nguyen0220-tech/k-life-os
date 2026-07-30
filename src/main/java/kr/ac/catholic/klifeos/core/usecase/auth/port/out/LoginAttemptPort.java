package kr.ac.catholic.klifeos.core.usecase.auth.port.out;

public interface LoginAttemptPort {
    boolean isBlocked(String username);

    void loginFailed(String username);

    void loginSuccess(String username);
}
