package com.example.rag_system.document.dto;

import com.example.rag_system.document.DocumentStatus;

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