package kr.ac.catholic.klifeos.core.usecase.auth.port.in;

import kr.ac.catholic.klifeos.core.result.AuthResult;

public interface RefreshTokenUseCase {
    AuthResult execute(String refreshTokenStr);
}
