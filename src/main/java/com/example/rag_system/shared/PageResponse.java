package com.example.rag_system.shared;

import lombok.Builder;

@Builder
public record PageResponse<T> (
    int page,
    int size,
    int totalPage,
    int totalElement,
    boolean firstPage,
    boolean lastPage,
    T data
) {
}
