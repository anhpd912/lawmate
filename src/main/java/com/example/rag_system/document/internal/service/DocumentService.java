package com.example.rag_system.document.internal.service;

import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.rag_system.document.api.dto.DocumentUploadResponse;
import com.example.rag_system.document.internal.domain.Document;
import com.example.rag_system.document.internal.domain.DocumentStatus;
import com.example.rag_system.document.internal.domain.FileStorage;
import com.example.rag_system.document.internal.exception.DuplicateDocumentException;
import com.example.rag_system.document.internal.repository.DocumentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DocumentService {
    private final DocumentRepository documentRepository;
    private final FileStorage fileStorage;

    public DocumentUploadResponse uploadDocument(MultipartFile file) {
        documentRepository.findBySha256(generateSha256Hash(file)).ifPresent(e -> {
            throw new DuplicateDocumentException("This document is uploaded.");
        });;
        String storageKey = fileStorage.store(file);
        Document document = new Document();
        document.setFileName(file.getOriginalFilename());
        document.setStorageKey(storageKey);
        document.setSha256(generateSha256Hash(file));
        document.setStatus(DocumentStatus.IN_QUEUE);
        document.setFileSizeBytes(file.getSize());
        document = documentRepository.save(document);
        return DocumentUploadResponse.builder()
                .documentId(document.getId().toString())
                .status(document.getStatus())
                .message(document.getErrorMessage())
                .build();
    }

    private String generateSha256Hash(MultipartFile file) {
        try {
            return DigestUtils.sha256Hex(file.getInputStream());
        } catch (Exception e) {
            throw new RuntimeException("Error generating SHA-256 hash", e);
        }
    }
}
