package kr.ac.catholic.klifeos.core.feature.auth.event;

import kr.ac.catholic.klifeos.core.shared.event.DomainEvent;

public record FindUsernameEvent(
        String email,
        String otp
) implements DomainEvent {
}
