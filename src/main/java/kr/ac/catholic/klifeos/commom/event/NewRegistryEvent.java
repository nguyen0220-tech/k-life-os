package kr.ac.catholic.klifeos.commom.event;

import kr.ac.catholic.klifeos.core.domain.DomainEvent;

public record NewRegistryEvent(
        String userFullName,
        String userEmail,
        String code
) implements DomainEvent {
}
