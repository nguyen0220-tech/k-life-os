package kr.ac.catholic.klifeos.core.usecase.auth;

import kr.ac.catholic.klifeos.core.common.annotation.UseCase;
import kr.ac.catholic.klifeos.core.usecase.auth.port.in.LogoutUseCase;
import kr.ac.catholic.klifeos.core.usecase.auth.port.out.RefreshTokenPort;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class LogoutUseCaseImpl implements LogoutUseCase {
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
