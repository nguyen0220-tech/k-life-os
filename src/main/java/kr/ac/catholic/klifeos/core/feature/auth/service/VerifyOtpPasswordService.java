package kr.ac.catholic.klifeos.core.feature.auth.service;

import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.result.FindPasswordResult;
import kr.ac.catholic.klifeos.commom.HelperUtils;
import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.exception.BadRequestException;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.usecase.VerifyOtpPasswordUseCase;
import kr.ac.catholic.klifeos.core.feature.auth.port.out.FindPasswordPort;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@UseCase
@RequiredArgsConstructor
public class VerifyOtpPasswordService implements VerifyOtpPasswordUseCase {
    private final FindPasswordPort findPasswordPort;

    @Override
    public String execute(String email, String otp) {
        String emailNor = HelperUtils.normalizeString(email);

        if (findPasswordPort.isMaxAttempts(emailNor)) {
            throw new IllegalStateException("코드입력이 제한됩니다. 다시 시도하세요");
        }

        FindPasswordResult result = findPasswordPort.getPasswordResult(emailNor);

        if (result == null) {
            throw new BadRequestException("OTP 유효기간이 자났거나 비번 찾기 요청하지 않았습니다");
        }

        if (!result.getOtp().equals(otp)) {
            findPasswordPort.verifyFailed(emailNor);

            throw new BadRequestException("OTP 다시 확인하세요");
        }

        findPasswordPort.verifySuccess(emailNor);

        User user = result.getUser();
        String resetToken = generateResetToken();
        findPasswordPort.issueResetPassword(resetToken, user);

        return resetToken;
    }

    private String generateResetToken() {
        return UUID.randomUUID().toString();
    }
}
