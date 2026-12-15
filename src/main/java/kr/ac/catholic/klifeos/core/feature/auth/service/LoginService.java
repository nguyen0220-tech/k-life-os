package kr.ac.catholic.klifeos.core.feature.auth.service;

import kr.ac.catholic.klifeos.commom.HelperUtils;
import kr.ac.catholic.klifeos.core.domain.RefreshToken;
import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.exception.AccountBlockedException;
import kr.ac.catholic.klifeos.core.exception.AccountInactiveException;
import kr.ac.catholic.klifeos.core.exception.InvalidCredentialsException;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.command.LoginCommand;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.result.AuthResult;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.usecase.LoginUseCase;
import kr.ac.catholic.klifeos.core.feature.auth.port.out.*;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import lombok.RequiredArgsConstructor;

import java.time.Clock;
import java.time.LocalDateTime;

@UseCase
@RequiredArgsConstructor
public class LoginService implements LoginUseCase {
    private final Clock clock;
    private final AuthenticationPort authenticationPort;
    private final LoginAttemptPort loginAttemptPort;
    private final PasswordEncoderPort passwordEncoderPort;
    private final TokenGeneratorPort tokenGeneratorPort;
    private final RefreshTokenPort refreshTokenPort;

    @Override
    public AuthResult execute(LoginCommand command) {
        String username = command.getUsername();

        if (loginAttemptPort.isBlocked(username)) {
            throw new AccountBlockedException("계정이 잠금 상태입니다. 10분 후에 로그인해 주세요.");
        }

        User user = authenticationPort.loadUserUsername(command.getUsername())
                .orElseThrow(() -> new InvalidCredentialsException("아디디나 비밀번호를 다시 확인하세요"));

        if (!passwordEncoderPort.matches(command.getPassword(), user.getPassword())) {
            loginAttemptPort.loginFailed(username);
            throw new InvalidCredentialsException("아이디나 비밀번호를 다시 확인하세요");
        }

        if (user.getIsBlocked()) {
            throw new AccountBlockedException("계정이 잠겼습니다.");
        }

        if (!user.getEnabled()) {
            throw new AccountInactiveException("계정이 아직 활성화되지 않았습니다.");
        }

        loginAttemptPort.loginSuccess(username);

        String deviceId = command.getDeviceId();
        String accessToken = tokenGeneratorPort.generateAccessToken(user, deviceId);
        String refreshTokenStr = tokenGeneratorPort.generateRefreshToken();

        refreshTokenPort.revokeTokenByUserIdAndDeviceId(user.getId(), deviceId);
        RefreshToken refreshToken = RefreshToken.create(
                refreshTokenStr,
                user,
                deviceId,
                LocalDateTime.now(clock)
        );

        refreshTokenPort.save(refreshToken);

        return new AuthResult(
                HelperUtils.extractFullName(user.getFirstName(), user.getLastName()),
                accessToken,
                refreshTokenStr
        );
    }
}
