package kr.ac.catholic.klifeos.commom.event;

import kr.ac.catholic.klifeos.core.domain.DomainEvent;

public record ChangePasswordSuccessEvent(
        Long userId,
        String currentDeviceId
) implements DomainEvent {
}
