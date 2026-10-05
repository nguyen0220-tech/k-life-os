package kr.ac.catholic.klifeos.core.feature.auth.port.in.usecase;

import kr.ac.catholic.klifeos.core.feature.auth.port.in.result.AuthResult;

public interface RefreshTokenUseCase {
    AuthResult execute(String refreshTokenStr);
}
