//package kr.ac.catholic.klifeos.auth.core.listener;
//
//import kr.ac.catholic.klifeos.auth.core.event.NewRegistryEvent;
//import org.springframework.context.event.EventListener;
//import org.springframework.scheduling.annotation.Async;
//import org.springframework.stereotype.Component;
//
//@Component
//public class NewRegistryListener {
//
//    @Async
//    @EventListener
//    public void handleNewRegistryEvent(NewRegistryEvent event) {
//        System.out.println("New Registry Event Received");
//        System.out.println("name: " + event.userFullName() + ", email: " + event.userEmail()
//                + ", token: " + event.verifyToken() + ", retry: " + event.retry());
//    }
//}
