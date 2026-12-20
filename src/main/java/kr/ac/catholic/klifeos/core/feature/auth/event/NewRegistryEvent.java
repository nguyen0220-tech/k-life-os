package kr.ac.catholic.klifeos.core.feature.auth.event;

import kr.ac.catholic.klifeos.core.shared.event.DomainEvent;

public record NewRegistryEvent(
        String userFullName,
        String userEmail,
        String code
) implements DomainEvent {
}
