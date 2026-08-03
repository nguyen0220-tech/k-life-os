package kr.ac.catholic.klifeos.commom.event;

import kr.ac.catholic.klifeos.core.domain.DomainEvent;

public record FindPasswordEvent(
        String email,
        String otp
) implements DomainEvent {
}
