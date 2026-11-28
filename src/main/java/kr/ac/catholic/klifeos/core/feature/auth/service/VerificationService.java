package kr.ac.catholic.klifeos.core.feature.auth.service;

import kr.ac.catholic.klifeos.commom.HelperUtils;
import kr.ac.catholic.klifeos.commom.event.NewRegistryEvent;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.AccountVerification;
import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.exception.BadRequestException;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.usecase.VerificationUseCase;
import kr.ac.catholic.klifeos.core.feature.auth.port.out.AccountVerificationPort;
import kr.ac.catholic.klifeos.core.shared.event.EventPublisherPort;
import kr.ac.catholic.klifeos.core.feature.auth.port.out.AuthenticationPort;
import lombok.RequiredArgsConstructor;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.UUID;

@UseCase
@RequiredArgsConstructor
public class VerificationService implements VerificationUseCase {
    private static final long VERIFICATION_EXPIRY_MINUTES = 15;

    private final Clock clock;
    private final AccountVerificationPort accountVerificationPort;
    private final AuthenticationPort authenticationPort;
    private final EventPublisherPort publisherPort;

    @Override
    public String execute(String code) {
        AccountVerification verification = accountVerificationPort.findByCode(code)
                .orElseThrow(() -> new BadRequestException("인증 실패"));

        LocalDateTime now = LocalDateTime.now(clock);
        if (verification.getExpiryDate().isBefore(now)) {
            resendVerifyCode(verification, now);

            return "인증 기간이 만료되었습니다. 새로 에메일이 발송됩니다.";
        }

        User user = verification.getUser();
        if (user.getEnabled()) {
            return "이미 확정된 계정입니다.";
        }

        user.setEnabled(true);
        authenticationPort.updateAccountStatus(user);

        accountVerificationPort.deleteById(verification.getId());

        return "새로운 계정이 정상적으로 확정되었습니다";
    }

    private void resendVerifyCode(AccountVerification verification, LocalDateTime now) {
        verification.setCode(UUID.randomUUID().toString());
        verification.setCreated(now);
        verification.setExpiryDate(
                now.plusMinutes(VERIFICATION_EXPIRY_MINUTES)
        );
        accountVerificationPort.save(verification);

        User user = verification.getUser();
        publisherPort.publish(
                new NewRegistryEvent(
                        HelperUtils.extractFullName(user.getFirstName(), user.getLastName()),
                        user.getEmail(),
                        verification.getCode()));
    }
}
