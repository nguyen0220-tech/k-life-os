package kr.ac.catholic.klifeos.core.usecase.auth;

import kr.ac.catholic.klifeos.core.common.EventPublisherPort;
import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.exception.BadRequestException;
import kr.ac.catholic.klifeos.core.usecase.auth.port.in.ResetPasswordUseCase;
import kr.ac.catholic.klifeos.core.usecase.auth.port.out.FindPasswordPort;
import kr.ac.catholic.klifeos.core.usecase.auth.port.out.PasswordEncoderPort;
import kr.ac.catholic.klifeos.core.usecase.usermanager.port.out.UserPort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ResetPasswordUseCaseImpl implements ResetPasswordUseCase {
    private final FindPasswordPort findPasswordPort;
    private final PasswordEncoderPort passwordEncoderPort;
    private final UserPort userPort;
    private final EventPublisherPort publisherPort;

    @Override
    public String execute(String resetToken, String newPassword, String confirmPassword) {
        User user = findPasswordPort.getUser(resetToken);
        if (user == null) {
            throw new BadRequestException("비밀번호 설정기간이 지났습니다");
        }

        if (!newPassword.equals(confirmPassword)) {
            throw new BadRequestException("비밀번호가 일치하지 않습니다");
        }

        String encodedPassword = passwordEncoderPort.encode(newPassword);
        user.setPassword(encodedPassword);
        userPort.save(user);

        findPasswordPort.resetPasswordSuccess(resetToken);
//  todo      publisherPort.publish(); phát sự kiện để đăng xuất thu hồi token,...

        return "비밀번호가 변경되었습니다";
    }
}
