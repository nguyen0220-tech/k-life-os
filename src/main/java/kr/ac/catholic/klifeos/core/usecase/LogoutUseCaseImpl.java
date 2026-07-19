package kr.ac.catholic.klifeos.core.usecase;

import kr.ac.catholic.klifeos.core.usecase.port.in.auth.LogoutUseCase;
import kr.ac.catholic.klifeos.core.usecase.port.out.RefreshTokenPort;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
public class LogoutUseCaseImpl implements LogoutUseCase {
    private final RefreshTokenPort refreshTokenPort;

    @Override
    @Transactional
    public String execute(String refreshTokenStr) {
        int deleted = refreshTokenPort.deleteByRefreshToken(refreshTokenStr);

        if (deleted == 0) {
            throw new IllegalStateException("로그아웃 실패");
        }

        return "로그아웃 성공";
    }
}
