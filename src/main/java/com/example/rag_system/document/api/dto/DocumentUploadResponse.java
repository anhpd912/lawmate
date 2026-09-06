package com.example.rag_system.document.api.dto;

import com.example.rag_system.document.internal.domain.DocumentStatus;

import lombok.Builder;

/**
 * DocumentUploadResponse
 */
@Builder
public record DocumentUploadResponse (

    String message,
    String documentId,
    DocumentStatus status
) {

}