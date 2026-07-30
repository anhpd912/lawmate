package com.example.rag_system.shared;

import org.springframework.http.HttpStatus;

public abstract class BaseBusinessException extends RuntimeException {
    private final HttpStatus status;

    public BaseBusinessException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }
    public HttpStatus getStatus() { return status; }
}