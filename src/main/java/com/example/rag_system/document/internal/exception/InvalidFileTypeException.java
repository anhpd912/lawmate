package com.example.rag_system.document.internal.exception;

import org.springframework.http.HttpStatus;

import com.example.rag_system.shared.BaseBusinessException;

public class InvalidFileTypeException extends BaseBusinessException {
    public InvalidFileTypeException(String message){
        super(message, HttpStatus.BAD_REQUEST);
    }    
}
