package kr.ac.catholic.klifeos.core.usecase.auth;

import kr.ac.catholic.klifeos.commom.HelperUtils;
import kr.ac.catholic.klifeos.commom.NewRegistryEvent;
import kr.ac.catholic.klifeos.core.domain.AccountVerification;
import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.exception.BadRequestException;
import kr.ac.catholic.klifeos.core.usecase.auth.port.in.VerificationUseCase;
import kr.ac.catholic.klifeos.core.usecase.auth.port.out.AccountVerificationPort;
import kr.ac.catholic.klifeos.core.common.EventPublisherPort;
import kr.ac.catholic.klifeos.core.usecase.auth.port.out.UpdateAccountStatusPort;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@RequiredArgsConstructor
public class VerificationUseCaseImpl implements VerificationUseCase {
    private final AccountVerificationPort accountVerificationPort;
    private final UpdateAccountStatusPort updateAccountStatusPort;
    private final EventPublisherPort publisherPort;

    @Override
    public String execute(String code) {
        AccountVerification verification = accountVerificationPort.findByCode(code)
                .orElseThrow(() -> new BadRequestException("인증 실패"));

        if (verification.getExpiryDate().isBefore(LocalDateTime.now())) {
            resendVerifyCode(verification);

            return "인증 기간이 만료되었습니다. 새로 에메일이 발송됩니다.";
        }

        User user = verification.getUser();
        if (user.isEnabled()) {
            return "이미 확정된 계정입니다.";
        }

        user.setEnabled(true);
        updateAccountStatusPort.updateAccountStatus(user);

        accountVerificationPort.deleteById(verification.getId());

        return "새로운 계정이 정상적으로 확정되었습니다";
    }

    private void resendVerifyCode(AccountVerification verification) {
        verification.setCode(UUID.randomUUID().toString());
        verification.setCreated(LocalDateTime.now());
        verification.setExpiryDate(LocalDateTime.now().plusMinutes(15));
        accountVerificationPort.save(verification);

        User user = verification.getUser();
        publisherPort.publish(
                new NewRegistryEvent(
                        HelperUtils.extractFullName(user.getFirstName(), user.getLastName()),
                        user.getEmail(),
                        verification.getCode()));
    }
}
