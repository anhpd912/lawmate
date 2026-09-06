package com.example.rag_system.document;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import com.example.rag_system.document.internal.domain.FileStorage;
import com.example.rag_system.document.internal.exception.DuplicateDocumentException;
import com.example.rag_system.document.internal.exception.InvalidFileTypeException;

@Component
public class LocalFileStorage implements FileStorage {

    @Value("${lawmate.storage.path}")
    private String storagePath;

    @Override
    public String store(MultipartFile file) {
        // Implement logic to store the file locally and return a storage key
        if (file.isEmpty()) {
            throw new InvalidFileTypeException("File is empty");
        }
        // Validate file name to prevent directory traversal attacks
        String originalFilename = file.getOriginalFilename();
        if (originalFilename.contains("..")) {
            throw new InvalidFileTypeException("Invalid file path");
        }
        // Create the storage directory if it doesn't exist
        try {
            Files.createDirectories(Path.of(storagePath));
        } catch (Exception e) {
            throw new RuntimeException("Error creating storage directory", e);
        }

        String fileExtension = "";
        if (originalFilename.contains(".")) {
            fileExtension = originalFilename.substring(originalFilename.lastIndexOf("."));
        }
        String generatedFileName = UUID.randomUUID().toString() + fileExtension;
        try {
            // Check if the file already exists
            Path filePath = Path.of(storagePath, generatedFileName);
            if (Files.exists(filePath)) {
                throw new DuplicateDocumentException("File already exists");
            }
            // Store the file in the local storage
            Files.copy(file.getInputStream(), filePath);
            // Return string like "storageKey" which can be used to retrieve the file later
            return storagePath + "/" + generatedFileName;
        } catch (Exception e) {
            throw new RuntimeException("Error storing file", e);
        }
    }

    @Override
    public InputStream read(String storageKey) {
        // Implement logic to read the file from local storage using the storage key
        return null;
    }

    @Override
    public void delete(String storageKey) {
        // Implement logic to delete the file from local storage using the storage key
    }
}

   
