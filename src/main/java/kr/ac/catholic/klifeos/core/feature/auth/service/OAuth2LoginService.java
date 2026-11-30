package kr.ac.catholic.klifeos.core.feature.auth.service;

import kr.ac.catholic.klifeos.core.domain.OAuth2Account;
import kr.ac.catholic.klifeos.core.domain.RefreshToken;
import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.domain.UserAvatar;
import kr.ac.catholic.klifeos.core.domain.constant.OAuth2Provider;
import kr.ac.catholic.klifeos.core.exception.AccountBlockedException;
import kr.ac.catholic.klifeos.core.exception.AccountInactiveException;
import kr.ac.catholic.klifeos.core.exception.AccountLinkRequiredException;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.command.OAuth2LoginCommand;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.command.RegistryCommand;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.result.AuthResult;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.usecase.OAuth2LoginUseCase;
import kr.ac.catholic.klifeos.core.feature.auth.port.out.*;
import kr.ac.catholic.klifeos.core.feature.manager.port.out.UserPort;
import kr.ac.catholic.klifeos.core.feature.profile.port.out.UserAvatarPort;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import lombok.RequiredArgsConstructor;

import java.security.SecureRandom;
import java.time.Clock;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@UseCase
@RequiredArgsConstructor
public class OAuth2LoginService implements OAuth2LoginUseCase {
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();
    private static final String CHARACTERS =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final int RANDOM_PASSWORD_LENGTH = 10;

    private final Clock clock;
    private final OAuth2AccountPort oAuth2AccountPort;
    private final TokenGeneratorPort tokenGeneratorPort;
    private final RefreshTokenPort refreshTokenPort;
    private final AuthenticationPort authenticationPort;
    private final UserPort userPort;
    private final PasswordEncoderPort passwordEncoderPort;
    private final UserAvatarPort userAvatarPort;

    @Override
    public AuthResult execute(OAuth2LoginCommand command, String deviceId) {
//        kiểm tra xem đã liên kết chưa
        OAuth2Provider provider = command.provider();
        String providerId = command.providerId();
        Optional<OAuth2Account> oAuthOptional = oAuth2AccountPort.getOAuth2AccountByProviderAndSub(
                provider, providerId
        );

//        nếu đã liên kết thì tạo access token + refresh token
        if (oAuthOptional.isPresent()) {
            User user = oAuthOptional.get().getUser();
            validateUserStatus(user);

            return directLogin(user, deviceId);
        }
//        nếu chưa liên kết sẽ kiểm tra email đã được dùng để tạo user chưa
        String email = command.email();
        Optional<User> userOptional = authenticationPort.getUserByEmail(email);
//        nếu đã dùng email đăng kí trước đó rồi thông báo lỗi email đã được đăng kí trước đó
        if (userOptional.isPresent()) {
            throw new AccountLinkRequiredException(
                    "이미 가입된 계정입니다. 기존 계정으로 로그인한 후 구글 계정을 연동해 주세요."
            );
        }

//          Tạo User mới
        User newUser = new User();
        newUser.setUsername(generateRandomString());
        newUser.setPassword(passwordEncoderPort.encode(generateRandomString()));
        newUser.registerWithOAuth2(
                toRegistryCommand(command), LocalDateTime.now(clock)
        );

        User savedUser = userPort.save(newUser);

        // Liên kết OAuth2
        saveOAuth2Account(savedUser, provider, providerId, email);

        // Lưu avatar nếu có
        if (command.picture() != null && !command.picture().isBlank()) {
            saveUserAvatar(savedUser, command.picture());
        }

        return directLogin(savedUser, deviceId);
    }

    private void validateUserStatus(User user) {
        if (Boolean.TRUE.equals(user.getIsBlocked())) {
            throw new AccountBlockedException("계정이 잠겼습니다.");
        }

        if (!Boolean.TRUE.equals(user.getEnabled())) {
            throw new AccountInactiveException("계정이 비활성화되었습니다.");
        }
    }

    private RegistryCommand toRegistryCommand(OAuth2LoginCommand command) {
        return new RegistryCommand(
                command.email(),
                command.phoneNumber(),
                command.givenName(),
                command.familyName()
        );
    }

    private String generateRandomString() {
        StringBuilder result = new StringBuilder(RANDOM_PASSWORD_LENGTH);
        for (int i = 0; i < RANDOM_PASSWORD_LENGTH; i++) {
            int randomIndex = SECURE_RANDOM.nextInt(CHARACTERS.length());
            result.append(CHARACTERS.charAt(randomIndex));
        }
        return result.toString();
    }

    //    xử lý đăng nhập
    private AuthResult directLogin(User user, String deviceId) {
        String accessToken = tokenGeneratorPort.generateAccessToken(user, deviceId);
        String refreshTokenStr = tokenGeneratorPort.generateRefreshToken();

        refreshTokenPort.revokeTokenByUserIdAndDeviceId(user.getId(), deviceId);
        RefreshToken refreshToken = RefreshToken.create(
                refreshTokenStr, user, deviceId, LocalDateTime.now(clock)
        );

        refreshTokenPort.save(refreshToken);
        String fullName = Stream
                .of(user.getFirstName(), user.getLastName())
                .filter(Objects::nonNull)
                .filter(name -> !name.isBlank())
                .collect(Collectors.joining(" "));

        return new AuthResult(
                fullName,
                accessToken,
                refreshTokenStr
        );
    }

    private void saveOAuth2Account(
            User user, OAuth2Provider provider, String providerId, String email) {
        OAuth2Account oAuth2Account = new OAuth2Account();
        oAuth2Account.createNewOAuth2Account(
                user, provider, providerId, email
        );

        oAuth2AccountPort.save(oAuth2Account);
    }

    private void saveUserAvatar(User user, String picture) {
        UserAvatar userAvatar = new UserAvatar();
        userAvatar.setUser(user);
        userAvatar.setAvatar(picture, null);

        userAvatarPort.save(userAvatar);
    }
}
