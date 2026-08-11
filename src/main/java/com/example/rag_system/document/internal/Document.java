package com.example.rag_system.document.internal;

import java.time.Instant;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;

import com.example.rag_system.document.DocumentStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Document {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID id;
    String fileName;
    String storageKey;
    @Column(unique = true)
    String sha256;
    DocumentStatus status;
    String errorMessage;
    Integer chunkCount;
    Long fileSizeBytes;
    @CreationTimestamp
    Instant createdAt;
    @CreationTimestamp
    Instant updatedAt;
}
