package kr.ac.catholic.klifeos.core.usecase;

import kr.ac.catholic.klifeos.commom.HelperUtils;
import kr.ac.catholic.klifeos.commom.NewRegistryEvent;
import kr.ac.catholic.klifeos.core.domain.AccountVerifyToken;
import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.exception.AlreadyExistsException;
import kr.ac.catholic.klifeos.core.usecase.port.in.auth.RegistryCommand;
import kr.ac.catholic.klifeos.core.usecase.port.in.auth.RegistryUseCase;
import kr.ac.catholic.klifeos.core.usecase.port.out.AccountVerifyTokenPort;
import kr.ac.catholic.klifeos.core.usecase.port.out.EventPublisherPort;
import kr.ac.catholic.klifeos.core.usecase.port.out.LoadUserPort;
import kr.ac.catholic.klifeos.core.usecase.port.out.PasswordEncoderPort;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
public class RegistryUseCaseImpl implements RegistryUseCase {
    private final LoadUserPort userPort;
    private final PasswordEncoderPort passwordEncoderPort;
    private final AccountVerifyTokenPort verifyTokenPort;
    private final EventPublisherPort publisherPort;

    @Override
    public String execute(RegistryCommand command) {
        Optional<User> userOpt = userPort.getByUsername(command.getUsername());
        if (userOpt.isPresent()) {
            System.out.println("user ton tai");
            User user = userOpt.get();
            if (!user.isEnabled()) {
                verifyUserProcess(user);
                return "이미 등록된 이메일입니다. 최신 정보로 갱신되었으며 인증 이메일을 다시 발송했습니다.";

            } else {
                throw new AlreadyExistsException("사용중인 계정입니다.아이디나 비밀번호를 잊으신 경우 ID/PW 찾기 기능을 이용하세요. ");
            }
        }

        User newUser = new User();
        newUser.setPassword(passwordEncoderPort.encode(command.getPassword()));
        newUser.setNewUserInfo(command);

        User rs = userPort.save(newUser);
        verifyUserProcess(rs);

        return "회원 가입해 주셔 감사합니다. 이메일 (" + HelperUtils.encodeEmail(newUser.getEmail()) + ")을 확인해 주세요";

    }

    private void verifyUserProcess(User user) {
        Optional<AccountVerifyToken> verifyTokenOpt = verifyTokenPort.findByUserId(user.getId());

        LocalDateTime now = LocalDateTime.now();
        AccountVerifyToken verifyToken;

        if (verifyTokenOpt.isPresent()) {
            verifyToken = verifyTokenOpt.get();

            //LAZY RESET
            if (verifyToken.getCreated().toLocalDate().isBefore(now.toLocalDate())) {
                verifyToken.setRetry(0);
            }

            if (verifyToken.getCreated().isAfter(LocalDateTime.now().minusMinutes(3))) {
                throw new IllegalStateException("3분 후에 시도해주세요.");
            }

            final int MAX_RETRY_ONE_DAY = 5;
            if (verifyToken.getRetry() >= MAX_RETRY_ONE_DAY) {
                throw new IllegalStateException("5번 이상 시도했으므로 내일 다시 시도해 주세요.");
            }

            verifyToken.reissueVerifyToken();
            verifyToken.setRetry(verifyToken.getRetry() + 1);
        } else {
            String token = UUID.randomUUID().toString();

            verifyToken = new AccountVerifyToken();
            verifyToken.setUser(user);
            verifyToken.setVerifyToken(token);
            verifyToken.setExpiryDate(LocalDateTime.now().plusMinutes(15));
            verifyToken.setRetry(1);
            verifyToken.setCreated(LocalDateTime.now());
        }

        verifyTokenPort.save(verifyToken);

        publisherPort.publish(new NewRegistryEvent(
                HelperUtils.extractFullName(user),
                user.getEmail(),
                verifyToken.getVerifyToken()
        ));

    }
}
