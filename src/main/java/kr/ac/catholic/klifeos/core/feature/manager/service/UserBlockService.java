package kr.ac.catholic.klifeos.core.feature.manager.service;

import kr.ac.catholic.klifeos.core.feature.manager.event.UserBlockedEvent;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import kr.ac.catholic.klifeos.core.shared.event.EventPublisherPort;
import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.exception.ResourceNotFoundException;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.usecase.UserBlockUseCase;
import kr.ac.catholic.klifeos.core.feature.manager.port.out.UserPort;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class UserBlockService implements UserBlockUseCase {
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
