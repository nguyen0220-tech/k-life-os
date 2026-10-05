package kr.ac.catholic.klifeos.core.shared.event;

import kr.ac.catholic.klifeos.core.domain.DomainEvent;

public interface EventPublisherPort {
    void publish(DomainEvent event);
}
