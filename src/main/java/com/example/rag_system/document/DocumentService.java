package com.example.rag_system.document;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.rag_system.document.dto.DocumentUploadResponse;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DocumentService {
    private final DocumentUploadProducer documentUploadProducer;

    public DocumentUploadResponse uploadDocument(MultipartFile file){
        return null;
    }
}
