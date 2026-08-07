package com.example.rag_system.shared;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;


@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(Exception.class)
    public ResponseEntity<APIResponse> handleException(Exception e){
        return ResponseEntity.internalServerError().body(APIResponse.builder()
        .data(null)
        .message(IMessages.UNKNOWN_ERROR)
        .statusCode(StatusCode.UNKNOWN_ERROR)
        .build());
    }
    @ExceptionHandler(BaseBusinessException.class)
    public ResponseEntity<APIResponse> handleInvalidFileException(BaseBusinessException e){
        return ResponseEntity.internalServerError().body(APIResponse.builder()
        .data(null)
        .message(IMessages.BUSINESS_ERROR)
        .statusCode(StatusCode.BUSINESS_ERROR)
        .build());
    }
}
