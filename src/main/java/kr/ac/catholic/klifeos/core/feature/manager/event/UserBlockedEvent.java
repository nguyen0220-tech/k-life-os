package kr.ac.catholic.klifeos.core.feature.manager.event;

import kr.ac.catholic.klifeos.core.shared.event.DomainEvent;

public record UserBlockedEvent(
        Long userId,
        String email,
        String reason
) implements DomainEvent {
}
