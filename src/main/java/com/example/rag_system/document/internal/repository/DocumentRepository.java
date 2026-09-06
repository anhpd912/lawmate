package com.example.rag_system.document.internal.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.rag_system.document.internal.domain.Document;

public interface DocumentRepository extends JpaRepository<Document, UUID> {
    Optional<Document> findBySha256(String sha256);
}
