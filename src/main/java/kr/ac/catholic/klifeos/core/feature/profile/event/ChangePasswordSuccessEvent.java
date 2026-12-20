package kr.ac.catholic.klifeos.core.feature.profile.event;

import kr.ac.catholic.klifeos.core.shared.event.DomainEvent;

public record ChangePasswordSuccessEvent(
        Long userId,
        String currentDeviceId
) implements DomainEvent {
}
