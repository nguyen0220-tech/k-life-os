package kr.ac.catholic.klifeos.core.usecase.port.out;

import kr.ac.catholic.klifeos.core.domain.DomainEvent;

public interface EventPublisherPort {
    void publish(DomainEvent event);
}
