package kr.ac.catholic.klifeos.commom.event;

import kr.ac.catholic.klifeos.core.domain.DomainEvent;

public record UserBlockedEvent(
        Long userId,
        String email,
        String reason
) implements DomainEvent {
}
