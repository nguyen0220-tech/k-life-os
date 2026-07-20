package kr.ac.catholic.klifeos.adapter.out.notification;

import kr.ac.catholic.klifeos.commom.NewRegistryEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class UserRegistrationEventListener {

    @EventListener
    public void handleNewRegistryEvent(NewRegistryEvent event) {
        System.out.println("Bắt đầu gửi email tới: " + event.userEmail());
        System.out.println("token: " + event.verifyToken());
    }
}
