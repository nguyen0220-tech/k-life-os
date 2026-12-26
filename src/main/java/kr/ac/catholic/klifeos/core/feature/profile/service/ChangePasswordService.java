package kr.ac.catholic.klifeos.core.feature.profile.service;

import kr.ac.catholic.klifeos.core.feature.auth.port.out.OAuth2AccountPort;
import kr.ac.catholic.klifeos.core.feature.profile.event.ChangePasswordSuccessEvent;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.command.ChangePasswordCommand;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import kr.ac.catholic.klifeos.core.shared.event.EventPublisherPort;
import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.exception.BadRequestException;
import kr.ac.catholic.klifeos.core.exception.InvalidCredentialsException;
import kr.ac.catholic.klifeos.core.exception.ResourceNotFoundException;
import kr.ac.catholic.klifeos.core.feature.auth.port.out.PasswordEncoderPort;
import kr.ac.catholic.klifeos.core.feature.auth.port.out.TokenGeneratorPort;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.usecase.ChangePasswordUseCase;
import kr.ac.catholic.klifeos.core.feature.profile.port.out.UserProfilePort;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class ChangePasswordService implements ChangePasswordUseCase {
    private final UserProfilePort userProfilePort;
    private final PasswordEncoderPort passwordEncoderPort;
    private final OAuth2AccountPort oAuth2AccountPort;
    private final TokenGeneratorPort tokenGeneratorPort;
    private final EventPublisherPort publisherPort;

    @Override
    public String execute(Long userId, ChangePasswordCommand command, String accessToken) {
        User user = userProfilePort.loadUserProfileById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("user not found"));

        if (!passwordEncoderPort.matches(command.getOldPassword(), user.getPassword())) {
            throw new InvalidCredentialsException("현재 비밀번호를 다시 확인해주세요.");
        }

        if (passwordEncoderPort.matches(command.getNewPassword(), user.getPassword())) {
            throw new BadRequestException("새 비밀번호는 기존 비밀번호와 달라야 합니다");
        }

        if (user.isPasswordValid(command.getNewPassword())) {
            throw new BadRequestException("비밀번호는 8자 이상이며 숫자와 특수문자(!, @, #, $, %)를 포함해야 합니다.");
        }

        if (!command.getNewPassword().equals(command.getConfirmPassword())) {
            throw new IllegalArgumentException("새 비밀번호가 일치하지 않습니다.");
        }

        if (!user.isActive() || oAuth2AccountPort.existsByUserId(user.getId())) {
            throw new IllegalStateException("구글 연동 계정은 지원하지 않습니다.");
        }

        user.setPassword(passwordEncoderPort.encode(command.getNewPassword()));
        userProfilePort.saveProfile(user);

        String currentDeviceId = tokenGeneratorPort.extractDeviceId(accessToken);
        publisherPort.publish(new ChangePasswordSuccessEvent(userId, currentDeviceId));

        return "비밀번호가 변경되었습니다";
    }
}
