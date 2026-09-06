package com.example.rag_system.shared;

public class NotificationEvent {
    private String message;
    private String recipient;

    public NotificationEvent(String message, String recipient) {
        this.message = message;
        this.recipient = recipient;
    }

    public String getMessage() {
        return message;
    }

    public String getRecipient() {
        return recipient;
    }
}
