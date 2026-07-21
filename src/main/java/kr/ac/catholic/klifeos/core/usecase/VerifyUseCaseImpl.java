package kr.ac.catholic.klifeos.core.usecase;

import kr.ac.catholic.klifeos.commom.HelperUtils;
import kr.ac.catholic.klifeos.commom.NewRegistryEvent;
import kr.ac.catholic.klifeos.core.domain.AccountVerifyToken;
import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.exception.BadRequestException;
import kr.ac.catholic.klifeos.core.usecase.port.in.auth.VerifyUseCase;
import kr.ac.catholic.klifeos.core.usecase.port.out.AccountVerifyTokenPort;
import kr.ac.catholic.klifeos.core.usecase.port.out.EventPublisherPort;
import kr.ac.catholic.klifeos.core.usecase.port.out.LoadUserPort;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@RequiredArgsConstructor
public class VerifyUseCaseImpl implements VerifyUseCase {
    private final AccountVerifyTokenPort accountVerifyTokenPort;
    private final LoadUserPort loadUserPort;
    private final EventPublisherPort publisherPort;

    @Override
    public String execute(String verifyToken) {
        AccountVerifyToken token = accountVerifyTokenPort.findByToken(verifyToken);

        if (token == null) {
            throw new BadRequestException("인증 실패");
        }

        if (token.getExpiryDate().isBefore(LocalDateTime.now())) {
            resendVerifyToken(token);

            return "인증 기간이 만료되었습니다. 새로 에메일이 발송됩니다.";
        }

        User user = token.getUser();
        if (user.isEnabled()) {
            return "이미 확정된 계정입니다.";
        }

        user.setEnabled(true);
        loadUserPort.save(user);

        accountVerifyTokenPort.deleteById(token.getId());

        return "새로운 계정이 정상적으로 확정되었습니다";
    }

    private void resendVerifyToken(AccountVerifyToken verifyToken) {
        verifyToken.setVerifyToken(UUID.randomUUID().toString());
        verifyToken.setCreated(LocalDateTime.now());
        verifyToken.setExpiryDate(LocalDateTime.now().plusMinutes(15));
        accountVerifyTokenPort.save(verifyToken);

        User user = verifyToken.getUser();
        publisherPort.publish(
                new NewRegistryEvent(
                        HelperUtils.extractFullName(user),
                        user.getEmail(),
                        verifyToken.getVerifyToken()));
    }
}
