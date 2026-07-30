package com.example.rag_system.document.dto;

/**
 * DocumentUploadResponse
 */
public class DocumentUploadResponse {

    private String message;
    private String documentId;
    private UploadStatus status;

    static enum UploadStatus {
            IN_QUEUE,
            UPLOADING,
            UPLOADED
    }
}