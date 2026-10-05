package kr.ac.catholic.klifeos.core.feature.auth.service;

import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.result.FindUsernameResult;
import kr.ac.catholic.klifeos.core.exception.VerifyOtpFailureException;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.usecase.VerifyOtpUsernameUseCase;
import kr.ac.catholic.klifeos.core.feature.auth.port.out.FindUsernamePort;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class VerifyOtpUsernameService implements VerifyOtpUsernameUseCase {
    private final FindUsernamePort findUsernamePort;

    @Override
    public String execute(String email, String otp) {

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

        return result.getUsername();
    }
}
