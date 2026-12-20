package kr.ac.catholic.klifeos.adapter.out.event;

import kr.ac.catholic.klifeos.core.shared.event.DomainEvent;
import kr.ac.catholic.klifeos.core.shared.event.EventPublisherPort;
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
