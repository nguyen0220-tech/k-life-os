package kr.ac.catholic.klifeos.commom;

import kr.ac.catholic.klifeos.core.domain.DomainEvent;

public record NewRegistryEvent(
        String userFullName,
        String userEmail,
        String verifyToken
) implements DomainEvent {
}
