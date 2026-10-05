package kr.ac.catholic.klifeos.core.feature.auth.port.in.usecase;

public interface LogoutUseCase {
    String execute(String refreshTokenStr);
}
