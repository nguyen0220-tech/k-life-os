package kr.ac.catholic.klifeos.core.usecase.profile;

import kr.ac.catholic.klifeos.commom.event.ChangePasswordSuccessEvent;
import kr.ac.catholic.klifeos.core.command.ChangePasswordCommand;
import kr.ac.catholic.klifeos.core.common.annotation.UseCase;
import kr.ac.catholic.klifeos.core.common.event.EventPublisherPort;
import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.exception.BadRequestException;
import kr.ac.catholic.klifeos.core.exception.InvalidCredentialsException;
import kr.ac.catholic.klifeos.core.exception.ResourceNotFoundException;
import kr.ac.catholic.klifeos.core.usecase.auth.port.out.PasswordEncoderPort;
import kr.ac.catholic.klifeos.core.usecase.profile.port.in.ChangePasswordUseCase;
import kr.ac.catholic.klifeos.core.usecase.profile.port.out.UserProfilePort;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class ChangePasswordUseCaseImpl implements ChangePasswordUseCase {
    private final UserProfilePort userProfilePort;
    private final PasswordEncoderPort passwordEncoderPort;
    private final EventPublisherPort publisherPort;

    @Override
    public String execute(Long userId, ChangePasswordCommand command) {
        User user = userProfilePort.loadUserProfileById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("user not found"));

        if (!passwordEncoderPort.matches(command.getOldPassword(), user.getPassword())) {
            throw new InvalidCredentialsException("현재 비밀번호를 다시 확인하세여");
        }

        if (passwordEncoderPort.matches(command.getNewPassword(), user.getPassword())) {
            return "비밀번호가 변경되었습니다";
        }
        if (!user.isPasswordValid(command.getNewPassword())) {
            throw new BadRequestException("비밀번호는 8문자 이상(공백 제외), 숫자, 특기문자(!, @, #, $, %)를 모두 포함해야 합니다");
        }

        if (!command.getNewPassword().equals(command.getConfirmPassword())) {
            throw new IllegalArgumentException("새로 비밀번호가 확인되지 않습니다");
        }

        user.setPassword(passwordEncoderPort.encode(command.getNewPassword()));
        userProfilePort.saveProfile(user);

        // TODO event logout all drive

//        publisherPort.publish(new ChangePasswordSuccessEvent(userId, ));

        return "비밀번호가 변경되었습니다";
    }
}
