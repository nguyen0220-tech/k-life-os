package kr.ac.catholic.klifeos.core.feature.auth.service;

import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.exception.BadRequestException;
import kr.ac.catholic.klifeos.core.exception.TooManyRequestsException;
import kr.ac.catholic.klifeos.core.feature.auth.event.FindUsernameEvent;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.result.FindUsernameResult;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.usecase.FindUsernameUseCase;
import kr.ac.catholic.klifeos.core.feature.auth.port.out.AuthenticationPort;
import kr.ac.catholic.klifeos.core.feature.auth.port.out.FindUsernamePort;
import kr.ac.catholic.klifeos.core.feature.auth.port.out.OAuth2AccountPort;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import kr.ac.catholic.klifeos.core.shared.event.EventPublisherPort;
import lombok.RequiredArgsConstructor;

import java.security.SecureRandom;
import java.time.Clock;
import java.time.LocalDateTime;
import java.util.Optional;

@UseCase
@RequiredArgsConstructor
public class FindUsernameService implements FindUsernameUseCase {
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();
    private static final int BOUND_RANDOM = 1000000;
    private static final String GENERIC_MESSAGE = "아이디가 존재하면 이메일이 발송됩니다";

    private final Clock clock;
    private final AuthenticationPort authenticationPort;
    private final OAuth2AccountPort oAuth2AccountPort;
    private final FindUsernamePort findUsernamePort;
    private final EventPublisherPort publisher;

    @Override
    public String execute(String email) {
        if (!isValidEmail(email)) {
            throw new BadRequestException("이메일 형식이 올바르지 않습니다");
        }

        if (findUsernamePort.isRecentlyRequested(email)) {
            throw new TooManyRequestsException("1분 후에 다시 시도해주세요.");
        }

        Optional<User> userOpt = authenticationPort.getUserByEmail(email);
        if (userOpt.isEmpty()) {
            return GENERIC_MESSAGE;
        }

        User user = userOpt.get();

        if (!user.isActive() || oAuth2AccountPort.existsByUserId(user.getId())) {
            return GENERIC_MESSAGE;
        }

        String username = user.getUsername();
        String userEmail = user.getEmail();

        FindUsernameResult result = createUsernameResult(userEmail, username);
        findUsernamePort.issueVerification(userEmail, result);

        publisher.publish(new FindUsernameEvent(
                userEmail, result.getOtp()
        ));

        return GENERIC_MESSAGE;
    }

    private boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    private String generateOtp() {
        //đảm bảo luôn có 6 số kể cả khi random ra số nhỏ (ví dụ 001234)
        return String.format("%06d", SECURE_RANDOM.nextInt(BOUND_RANDOM));

    }

    private FindUsernameResult createUsernameResult(String email, String username) {
        return new FindUsernameResult(
                generateOtp(),
                email,
                username,
                0,
                LocalDateTime.now(clock)
        );
    }
}
