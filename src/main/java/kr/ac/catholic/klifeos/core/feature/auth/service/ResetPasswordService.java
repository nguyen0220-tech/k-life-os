package kr.ac.catholic.klifeos.core.feature.auth.service;

import kr.ac.catholic.klifeos.core.feature.auth.event.ResetPasswordSuccessEvent;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.command.ResetPasswordCommand;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import kr.ac.catholic.klifeos.core.shared.event.EventPublisherPort;
import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.exception.BadRequestException;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.usecase.ResetPasswordUseCase;
import kr.ac.catholic.klifeos.core.feature.auth.port.out.FindPasswordPort;
import kr.ac.catholic.klifeos.core.feature.auth.port.out.PasswordEncoderPort;
import kr.ac.catholic.klifeos.core.feature.manager.port.out.UserPort;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class ResetPasswordService implements ResetPasswordUseCase {
    private final FindPasswordPort findPasswordPort;
    private final PasswordEncoderPort passwordEncoderPort;
    private final UserPort userPort;
    private final EventPublisherPort publisherPort;

    @Override
    public String execute(ResetPasswordCommand command) {
        User user = findPasswordPort.getUser(command.getResetToken());
        if (user == null) {
            throw new BadRequestException("비밀번호 설정기간이 지났습니다");
        }

        if (!command.getNewPassword().equals(command.getNewPasswordConfirm())) {
            throw new BadRequestException("비밀번호가 일치하지 않습니다");
        }

        if (user.isPasswordValid(command.getNewPassword())) {
            throw new BadRequestException("비밀번호는 8자 이상이며 숫자와 특수문자(!, @, #, $, %)를 포함해야 합니다.");
        }
        String encodedPassword = passwordEncoderPort.encode(command.getNewPassword());
        user.setPassword(encodedPassword);
        userPort.save(user);

        findPasswordPort.resetPasswordSuccess(command.getResetToken());
        publisherPort.publish(new ResetPasswordSuccessEvent(user.getId()));

        return "비밀번호가 변경되었습니다";
    }
}
