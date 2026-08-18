package kr.ac.catholic.klifeos.core.usecase.usermanager;

import kr.ac.catholic.klifeos.commom.event.UserUnblockedEvent;
import kr.ac.catholic.klifeos.core.common.annotation.UseCase;
import kr.ac.catholic.klifeos.core.common.event.EventPublisherPort;
import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.exception.ResourceNotFoundException;
import kr.ac.catholic.klifeos.core.usecase.usermanager.port.in.UserUnblockUserCase;
import kr.ac.catholic.klifeos.core.usecase.usermanager.port.out.UserPort;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class UserUnblockUseCaseImpl implements UserUnblockUserCase {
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
