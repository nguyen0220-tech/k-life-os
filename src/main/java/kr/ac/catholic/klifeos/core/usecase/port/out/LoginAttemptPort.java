package kr.ac.catholic.klifeos.core.usecase.port.out;

public interface LoginAttemptPort {
    boolean isBlocked(String username);

    void loginFailed(String username);

    void loginSuccess(String username);
}
