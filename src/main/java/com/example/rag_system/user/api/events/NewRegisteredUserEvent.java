package com.example.rag_system.user.api.events;

import com.example.rag_system.shared.NotificationEvent;

public class NewRegisteredUserEvent extends NotificationEvent {
    private String username;

    public NewRegisteredUserEvent(String message, String recipient, String username) {
        super(message, recipient);
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
    
}
