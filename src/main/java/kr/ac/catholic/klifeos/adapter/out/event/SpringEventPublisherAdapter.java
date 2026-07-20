package kr.ac.catholic.klifeos.adapter.out.event;

import kr.ac.catholic.klifeos.core.domain.DomainEvent;
import kr.ac.catholic.klifeos.core.usecase.port.out.EventPublisherPort;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SpringEventPublisherAdapter implements EventPublisherPort {
    private final ApplicationEventPublisher publisher;


    @Override
    public void publish(DomainEvent event) {
        publisher.publishEvent(event);
    }
}
