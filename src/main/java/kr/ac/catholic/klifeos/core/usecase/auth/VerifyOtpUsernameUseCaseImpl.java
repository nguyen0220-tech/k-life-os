package kr.ac.catholic.klifeos.core.usecase.auth;

import kr.ac.catholic.klifeos.commom.FindUsernameResult;
import kr.ac.catholic.klifeos.commom.HelperUtils;
import kr.ac.catholic.klifeos.core.exception.BadRequestException;
import kr.ac.catholic.klifeos.core.exception.VerifyOtpFailureException;
import kr.ac.catholic.klifeos.core.usecase.auth.port.in.VerifyOtpUsernameUseCase;
import kr.ac.catholic.klifeos.core.usecase.auth.port.out.FindUsernamePort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class VerifyOtpUsernameUseCaseImpl implements VerifyOtpUsernameUseCase {
    private final FindUsernamePort findUsernamePort;

    @Override
    public String execute(String email, String otp) {
//        if (!HelperUtils.isEmail(email)) {
//            throw new BadRequestException("이메일 형식이 올바르지 않습니다");
//        }

        if (findUsernamePort.isMaxAttempts(email)) {
            throw new IllegalStateException("코드입력이 제한됩니다. 다시 시도하세요");
        }

        FindUsernameResult result = findUsernamePort.getResult(email);

        if (result == null) {
            throw new VerifyOtpFailureException("이메일이나 코드를 다시 확인하세요");
        }

        if (!otp.equals(result.getOtp())) {
            findUsernamePort.verifyFailure(email);

            int currentAttempts = findUsernamePort.getFailedAttempts(email);

            throw new VerifyOtpFailureException("코드 다시확인해주세요 (" + currentAttempts + "/5)");
        }
        findUsernamePort.verifySuccess(email);

        return "아이디 [" + result.getUsername() + "]입니다";
    }
}
