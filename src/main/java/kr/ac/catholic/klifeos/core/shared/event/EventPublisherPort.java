package kr.ac.catholic.klifeos.core.shared.event;

public interface EventPublisherPort {
    void publish(DomainEvent event);
}
