package com.example.rag_system.shared;

public enum StatusCode {
    UNKNOWN_ERROR(IMessages.UNKNOWN_ERROR),
    BUSINESS_ERROR(IMessages.BUSINESS_ERROR);
    private final String errorMessage;

    StatusCode(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public String getErrorMessage() {
        return errorMessage;
    }
}
