package kr.ac.catholic.klifeos.core.feature.auth.service;

import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.usecase.LogoutUseCase;
import kr.ac.catholic.klifeos.core.feature.auth.port.out.RefreshTokenPort;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class LogoutService implements LogoutUseCase {
    private final RefreshTokenPort refreshTokenPort;

    @Override
    public String execute(String refreshTokenStr) {
        int deleted = refreshTokenPort.deleteByRefreshToken(refreshTokenStr);

        if (deleted == 0) {
            throw new IllegalStateException("로그아웃 실패");
        }

        return "로그아웃 성공";
    }
}
