package kr.ac.catholic.klifeos.core.usecase.port.in.auth;

import kr.ac.catholic.klifeos.core.usecase.result.AuthResult;

public interface RefreshTokenUseCase {
    AuthResult execute(String refreshTokenStr);
}
