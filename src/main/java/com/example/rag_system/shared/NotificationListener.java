package com.example.rag_system.shared;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component 
public class NotificationListener {
    @EventListener 
    public void handleNotificationEvent(NotificationEvent event) {
        // Handle the notification event here
        System.out.println("Received notification: " + event.getMessage());
    }
}
