package kr.ac.catholic.klifeos.core.feature.auth.service;

import kr.ac.catholic.klifeos.commom.HelperUtils;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.RefreshToken;
import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.exception.ResourceNotFoundException;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.result.AuthResult;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.usecase.RefreshTokenUseCase;
import kr.ac.catholic.klifeos.core.feature.auth.port.out.RefreshTokenPort;
import kr.ac.catholic.klifeos.core.feature.auth.port.out.TokenGeneratorPort;
import lombok.RequiredArgsConstructor;

import java.time.Clock;
import java.time.LocalDateTime;

@UseCase
@RequiredArgsConstructor
public class RefreshTokenService implements RefreshTokenUseCase {
    private final Clock clock;
    private final RefreshTokenPort refreshTokenPort;
    private final TokenGeneratorPort tokenGeneratorPort;

    @Override
    public AuthResult execute(String refreshTokenStr) {
        RefreshToken refreshToken = refreshTokenPort.getByToken(refreshTokenStr)
                .orElseThrow(() -> new ResourceNotFoundException("Refresh token not found"));

        LocalDateTime now = LocalDateTime.now(clock);
        if (!refreshToken.isValid(now)) {
            throw new IllegalStateException("Invalid refresh token");
        }

        User user = refreshToken.getUser();

        refreshTokenPort.revokeTokenByUserIdAndDeviceId(
                user.getId(), refreshToken.getDeviceId());

        String accessToken = tokenGeneratorPort.generateAccessToken(user, refreshToken.getDeviceId());
        String newRefreshTokenStr = tokenGeneratorPort.generateRefreshToken();

        RefreshToken newRefreshToken = RefreshToken.create(
                newRefreshTokenStr,
                user,
                refreshToken.getDeviceId(),
                now
        );

        refreshTokenPort.save(newRefreshToken);

        return new AuthResult(
                HelperUtils.extractFullName(refreshToken.getUser().getFirstName(), refreshToken.getUser().getLastName()),
                accessToken,
                newRefreshTokenStr);
    }
}
