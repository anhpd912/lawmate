package com.example.rag_system.shared;

import lombok.Builder;

@Builder
public class APIResponse {
    String message;
    Object data;
    StatusCode statusCode;
}
