package kr.ac.catholic.klifeos.core.feature.auth.service;

import kr.ac.catholic.klifeos.core.feature.auth.event.NewRegistryEvent;
import kr.ac.catholic.klifeos.core.domain.AccountVerification;
import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.exception.AlreadyExistsException;
import kr.ac.catholic.klifeos.core.exception.BadRequestException;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.command.RegistryCommand;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.usecase.RegistryUseCase;
import kr.ac.catholic.klifeos.core.feature.auth.port.out.AccountVerificationPort;
import kr.ac.catholic.klifeos.core.feature.auth.port.out.PasswordEncoderPort;
import kr.ac.catholic.klifeos.core.feature.manager.port.out.UserPort;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import kr.ac.catholic.klifeos.core.shared.event.EventPublisherPort;
import lombok.RequiredArgsConstructor;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.Optional;

@UseCase
@RequiredArgsConstructor
public class RegistryService implements RegistryUseCase {
    private static final int MAX_RETRY_ONE_DAY = 5;

    private final Clock clock;
    private final UserPort userPort;
    private final PasswordEncoderPort passwordEncoderPort;
    private final AccountVerificationPort verificationPort;
    private final EventPublisherPort publisherPort;

    @Override
    public String execute(RegistryCommand command) {
        Optional<User> userOpt = userPort.getByUsername(command.getUsername());
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (!user.getEnabled()) {
                verifyUserProcess(user);
                return "이미 등록된 이메일입니다. 최신 정보로 갱신되었으며 인증 이메일을 다시 발송했습니다.";

            } else {
                throw new AlreadyExistsException("사용중인 계정입니다.아이디나 비밀번호를 잊으신 경우 ID/PW 찾기 기능을 이용하세요. ");
            }
        }

        User newUser = new User();
        if (newUser.isPasswordValid(command.getPassword())) {
            throw new BadRequestException("비밀번호는 8자 이상이며 숫자와 특수문자(!, @, #, $, %)를 포함해야 합니다.");
        }
        newUser.setPassword(passwordEncoderPort.encode(command.getPassword()));
        newUser.register(command);

        User result = userPort.save(newUser);
        verifyUserProcess(result);

        return "회원 가입해 주셔 감사합니다. 이메일 (" + encodeEmail(newUser.getEmail()) + ")을 확인해 주세요";

    }

    private void verifyUserProcess(User user) {
        Optional<AccountVerification> verificationOptional = verificationPort.findByUserId(user.getId());

        LocalDateTime now = LocalDateTime.now(clock);
        AccountVerification verification;

        if (verificationOptional.isPresent()) {
            verification = verificationOptional.get();

            //LAZY RESET
            if (verification.getCreated().toLocalDate().isBefore(now.toLocalDate())) {
                verification.setFailedAttempts(0);
            }

            if (verification.getCreated().isAfter(now.minusMinutes(3))) {
                throw new IllegalStateException("3분 후에 시도해주세요.");
            }

            if (verification.getFailedAttempts() >= MAX_RETRY_ONE_DAY) {
                throw new IllegalStateException("5번 이상 시도했으므로 내일 다시 시도해 주세요.");
            }

            verification.issue(now);
            verification.setFailedAttempts(verification.getFailedAttempts() + 1);
        } else {

            verification = new AccountVerification();
            verification.issue(now);
            verification.setUser(user);
            verification.setFailedAttempts(0);
        }

        verificationPort.save(verification);

        publisherPort.publish(new NewRegistryEvent(
                user.getFirstName() + " " + user.getLastName(),
                user.getEmail(),
                verification.getCode()
        ));

    }

    private String encodeEmail(String email) {
        StringBuilder rs = new StringBuilder();
        int domainIndex = email.indexOf("@");

        for (int i = 0; i < email.length(); i++) {
            if (i == 0 || i == domainIndex - 1 || i >= domainIndex) {
                rs.append(email.charAt(i));
            } else {
                rs.append("*");
            }
        }
        return rs.toString();
    }
}
