package com.myapp.chatapp.service;

import java.util.List;
import java.util.Optional;

public interface FileService {

    /**
     * Upload a file and create file metadata
     * Business Rule: Validates file before creating metadata (size, type, format)
     * @param fileName Original file name
     * @param filePath Path where the file is stored
     * @param fileSize File size in bytes (must meet size limits)
     * @param contentType MIME type of the file (must be allowed)
     * @param fileType Type of file (IMAGE, DOCUMENT, AUDIO, VIDEO, OTHER)
     * @return The ID of the created file metadata, or null if validation fails
     */
    Long uploadFile(String fileName, String filePath, Long fileSize, String contentType, String fileType);

    /**
     * Attach file metadata to a message
     * @param messageId Message ID
     * @param fileMetadataId File metadata ID
     * @return true if attached successfully, false if message or file not found
     */
    boolean attachFileToMessage(Long messageId, Long fileMetadataId);

    /**
     * Get file metadata by ID
     * @param fileMetadataId File metadata ID
     * @return File metadata data or empty if not found
     */
    Optional<FileMetadataData> getFileMetadataById(Long fileMetadataId);

    /**
     * Get all file metadata for a message
     * @param messageId Message ID
     * @return List of file metadata data
     */
    List<FileMetadataData> getFileMetadataByMessageId(Long messageId);

    /**
     * Delete file metadata and optionally the physical file
     * @param fileMetadataId File metadata ID
     * @param deletePhysicalFile true to also delete the physical file, false to keep it
     * @return true if deleted successfully, false if file metadata not found
     */
    boolean deleteFileMetadata(Long fileMetadataId, boolean deletePhysicalFile);

    /**
     * Get file path for download
     * @param fileMetadataId File metadata ID
     * @return File path or empty if not found
     */
    Optional<String> getFilePath(Long fileMetadataId);

    /**
     * Validate file before upload
     * @param fileName File name
     * @param fileSize File size in bytes
     * @param contentType MIME type
     * @return true if file is valid, false otherwise
     */
    boolean validateFile(String fileName, Long fileSize, String contentType);

    /**
     * Get file metadata by file path
     * @param filePath File path
     * @return File metadata data or empty if not found
     */
    Optional<FileMetadataData> getFileMetadataByPath(String filePath);

    // Business Rule Enforcement Methods

    /**
     * Validate file size meets business rules (maximum size limits)
     * @param fileSize File size in bytes
     * @return true if file size is within limits, false otherwise
     */
    boolean validateFileSize(Long fileSize);

    /**
     * Validate content type is allowed for upload
     * @param contentType MIME type
     * @return true if content type is allowed, false otherwise
     */
    boolean validateContentType(String contentType);

    /**
     * Validate file name meets business rules (format, length, etc.)
     * @param fileName File name
     * @return true if file name is valid, false otherwise
     */
    boolean validateFileName(String fileName);

    /**
     * Validate that file metadata can be attached to a message
     * @param messageId Message ID
     * @param fileMetadataId File metadata ID
     * @return true if attachment is valid, false otherwise
     */
    boolean validateFileAttachment(Long messageId, Long fileMetadataId);

    /**
     * File metadata data transfer object
     */
    record FileMetadataData(
            Long id,
            Long messageId,
            String filePath,
            String fileName,
            Long fileSize,
            String contentType,
            String fileType,
            java.time.Instant createdAt
    ) {}
}

