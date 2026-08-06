package com.example.rag_system.document.dto;

import lombok.Builder;

/**
 * DocumentUploadResponse
 */
@Builder
public record DocumentUploadResponse (

    String message,
    String documentId,
    UploadStatus status
) {

    static enum UploadStatus {
            IN_QUEUE,
            UPLOADING,
            UPLOADED
    }
}