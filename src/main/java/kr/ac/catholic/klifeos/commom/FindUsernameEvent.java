package kr.ac.catholic.klifeos.commom;

import kr.ac.catholic.klifeos.core.domain.DomainEvent;

public record FindUsernameEvent(
        String email,
        String otp
) implements DomainEvent {
}
