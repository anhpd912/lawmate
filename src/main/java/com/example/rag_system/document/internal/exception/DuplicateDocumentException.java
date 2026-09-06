package com.example.rag_system.document.internal.exception;

import org.springframework.http.HttpStatus;

import com.example.rag_system.shared.BaseBusinessException;

public class DuplicateDocumentException extends BaseBusinessException {
    public DuplicateDocumentException(String message) {
        super(message, HttpStatus.CONFLICT);
    }
    
}
