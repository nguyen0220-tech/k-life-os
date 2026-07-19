package kr.ac.catholic.klifeos.core.usecase.port.in.auth;

public interface LogoutUseCase {
    String execute(String refreshTokenStr);
}
