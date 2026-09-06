package com.example.rag_system.document.api;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.rag_system.document.internal.exception.InvalidFileTypeException;
import com.example.rag_system.document.internal.service.DocumentService;
import com.example.rag_system.shared.APIResponse;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
@RequestMapping("/docs")
@RequiredArgsConstructor
public class DocumentController {
    private final DocumentService documentService;

    @PostMapping(value = "/upload")
    public ResponseEntity<APIResponse<Object>> uploadDocument(@RequestParam("file") MultipartFile file) {
        String fileName = file.getOriginalFilename().toLowerCase();
        if (!(fileName.endsWith(".pdf") ||
                fileName.endsWith(".docx") ||
                fileName.endsWith(".doc"))) {
            throw new InvalidFileTypeException("Document must be pdf/docx/doc file. Please upload again.");
        }
        return ResponseEntity.ok(APIResponse.builder()
                .data(documentService.uploadDocument(file))
                .build());
    }

}
