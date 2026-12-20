package kr.ac.catholic.klifeos.core.feature.manager.service;

import kr.ac.catholic.klifeos.core.feature.manager.event.UserUnblockedEvent;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import kr.ac.catholic.klifeos.core.shared.event.EventPublisherPort;
import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.exception.ResourceNotFoundException;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.usecase.UserUnblockUserCase;
import kr.ac.catholic.klifeos.core.feature.manager.port.out.UserPort;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class UserUnblockService implements UserUnblockUserCase {
    private final UserPort userPort;
    private final EventPublisherPort publisherPort;

    @Override
    public String execute(Long userId) {
        User user = userPort.getById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (!user.getIsBlocked()) {
            return "un-blocked 사용자";
        }

        user.setIsBlocked(false);
        userPort.save(user);

        publisherPort.publish(new UserUnblockedEvent(userId));

        return "un-blocked 사용자";
    }
}
