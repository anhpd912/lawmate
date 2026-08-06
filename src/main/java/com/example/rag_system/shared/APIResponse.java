package com.example.rag_system.shared;

import lombok.Builder;

@Builder
public record APIResponse<T> (
    String message,
    T data,
    StatusCode statusCode
) {
} 