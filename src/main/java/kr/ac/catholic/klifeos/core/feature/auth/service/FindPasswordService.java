package kr.ac.catholic.klifeos.core.feature.auth.service;

import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.exception.TooManyRequestsException;
import kr.ac.catholic.klifeos.core.feature.auth.event.FindPasswordEvent;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.command.FindPasswordLimit;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.result.FindPasswordResult;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.usecase.FindPasswordUseCase;
import kr.ac.catholic.klifeos.core.feature.auth.port.out.AuthenticationPort;
import kr.ac.catholic.klifeos.core.feature.auth.port.out.FindPasswordPort;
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
public class FindPasswordService implements FindPasswordUseCase {
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();
    private static final int ONE_DAY_LIMIT = 3;
    private static final String GENERIC_MESSAGE = "아이디가 존재하면 이메일이 발송됩니다";

    private final Clock clock;
    private final FindPasswordPort findPasswordPort;
    private final AuthenticationPort authenticationPort;
    private final OAuth2AccountPort oAuth2AccountPort;
    private final EventPublisherPort publisherPort;

    @Override
    public String execute(String username, String email) {
        String usernameNor = username.trim();
        String emailNor = email.trim();

        if (findPasswordPort.isRecentlyRequested(usernameNor)) {
            throw new TooManyRequestsException("3분 후에 시도해주세요");
        }

        int todayAttempts = findPasswordPort.getCurrentAttempts(usernameNor);
        if (todayAttempts >= ONE_DAY_LIMIT) {
            throw new IllegalStateException("내일 다시 시도해주세요");
        }

        if (!findPasswordPort.existRateLimit(usernameNor)) {
            FindPasswordLimit limit = new FindPasswordLimit(1, LocalDateTime.now(clock));
            findPasswordPort.issueRateLimit(usernameNor, limit);
        } else {
            findPasswordPort.newRequested(usernameNor);
        }

        Optional<User> userOpt = authenticationPort.findByUsernameAndEmail(usernameNor, emailNor);

        if (userOpt.isEmpty()) {
            return GENERIC_MESSAGE;
        }

        User user = userOpt.get();
        if (!user.isActive() || oAuth2AccountPort.existsByUserId(user.getId())) {
            return GENERIC_MESSAGE;
        }

        FindPasswordResult result = createPasswordResult(user);

        findPasswordPort.issueOtp(emailNor, result);
        publisherPort.publish(new FindPasswordEvent(emailNor, result.getOtp()));

        return "아이디가 존재하면 이메일이 발송됩니다";
    }

    private String generateOtp() {
        return String.format("%06d", SECURE_RANDOM.nextInt(1000000));
    }

    private FindPasswordResult createPasswordResult(User user) {
        return new FindPasswordResult(user, generateOtp(), 0);
    }
}
