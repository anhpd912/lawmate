package com.example.rag_system.document.internal.domain;

import java.io.InputStream;

import org.springframework.web.multipart.MultipartFile;

public interface FileStorage {
    String store(MultipartFile file);
    InputStream read(String storageKey);
    void delete (String storageKey);
}
