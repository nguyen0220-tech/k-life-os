package kr.ac.catholic.klifeos.core.usecase.auth;

import kr.ac.catholic.klifeos.commom.HelperUtils;
import kr.ac.catholic.klifeos.core.common.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.RefreshToken;
import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.exception.ResourceNotFoundException;
import kr.ac.catholic.klifeos.core.result.AuthResult;
import kr.ac.catholic.klifeos.core.usecase.auth.port.in.RefreshTokenUseCase;
import kr.ac.catholic.klifeos.core.usecase.auth.port.out.RefreshTokenPort;
import kr.ac.catholic.klifeos.core.usecase.auth.port.out.TokenGeneratorPort;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class RefreshTokenUseCaseImpl implements RefreshTokenUseCase {
    private final RefreshTokenPort refreshTokenPort;
    private final TokenGeneratorPort tokenGeneratorPort;

    @Override
    public AuthResult execute(String refreshTokenStr) {
        RefreshToken refreshToken = refreshTokenPort.getByToken(refreshTokenStr)
                .orElseThrow(() -> new ResourceNotFoundException("Refresh token not found"));

        if (!refreshToken.isValid()) {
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
                refreshToken.getDeviceId());

        refreshTokenPort.save(newRefreshToken);

        return new AuthResult(
                HelperUtils.extractFullName(refreshToken.getUser().getFirstName(), refreshToken.getUser().getLastName()),
                accessToken,
                newRefreshTokenStr);
    }
}
