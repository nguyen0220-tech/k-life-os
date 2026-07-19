package kr.ac.catholic.klifeos.core.usecase.port.in.auth;

public interface RefreshTokenUseCase {
    AuthResult execute(String refreshTokenStr);
}
