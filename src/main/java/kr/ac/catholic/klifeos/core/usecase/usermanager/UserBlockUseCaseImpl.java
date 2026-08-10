package kr.ac.catholic.klifeos.core.usecase.usermanager;

import kr.ac.catholic.klifeos.commom.event.UserBlockedEvent;
import kr.ac.catholic.klifeos.core.common.EventPublisherPort;
import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.exception.ResourceNotFoundException;
import kr.ac.catholic.klifeos.core.usecase.usermanager.port.in.UserBlockUseCase;
import kr.ac.catholic.klifeos.core.usecase.usermanager.port.out.UserPort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class UserBlockUseCaseImpl implements UserBlockUseCase {
    private final UserPort userPort;
    private final EventPublisherPort publisherPort;

    @Override
    public String execute(Long userId, String reason) {
        User user = userPort.getById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("user not found"));

        user.validateUserStatus();

        user.setIsBlocked(true);
        userPort.save(user);

        publisherPort.publish(new UserBlockedEvent(userId, user.getEmail(), reason));

        return "blocked 사용자";
    }
}
