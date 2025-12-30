package com.myapp.chatapp.service;

import java.util.List;
import java.util.Optional;

public interface MessageService {

    /**
     * Send a text message
     * Business Rule: Ensures sender is an active participant in the chat
     * @param chatId Chat ID
     * @param senderId User ID of the sender (must be active participant)
     * @param content Message content
     * @return The ID of the created message, or null if message cannot be created (sender not participant)
     */
    Long sendTextMessage(Long chatId, Long senderId, String content);

    /**
     * Send a message with file attachment
     * Business Rule: Ensures sender is an active participant in the chat
     * @param chatId Chat ID
     * @param senderId User ID of the sender (must be active participant)
     * @param content Message content (optional, can be null)
     * @param messageType Type of message (IMAGE, FILE, AUDIO, VIDEO)
     * @param fileMetadataId ID of the file metadata (must be created via FileService first)
     * @return The ID of the created message, or null if message cannot be created (sender not participant)
     */
    Long sendFileMessage(Long chatId, Long senderId, String content, String messageType, Long fileMetadataId);

    /**
     * Get message by ID
     * Business Rule: Validates user has access to the chat containing this message
     * @param messageId Message ID
     * @param userId User ID requesting the message (must be participant in the chat)
     * @return Message data or empty if not found or access denied
     */
    Optional<MessageData> getMessageById(Long messageId, Long userId);

    /**
     * Get messages for a chat (paginated)
     * Business Rule: Validates user has access to chat before returning messages
     * @param chatId Chat ID
     * @param userId User ID requesting messages (must be participant)
     * @param page Page number (0-based)
     * @param size Page size
     * @return List of message data ordered by creation date (newest first), or empty if access denied
     */
    List<MessageData> getMessagesForChat(Long chatId, Long userId, int page, int size);

    /**
     * Get messages for a chat excluding deleted messages
     * Business Rule: Validates user has access to chat before returning messages
     * @param chatId Chat ID
     * @param userId User ID requesting messages (must be participant)
     * @param page Page number (0-based)
     * @param size Page size
     * @return List of non-deleted message data ordered by creation date (newest first), or empty if access denied
     */
    List<MessageData> getActiveMessagesForChat(Long chatId, Long userId, int page, int size);

    /**
     * Get recent messages for a chat
     * Business Rule: Validates user has access to chat before returning messages
     * @param chatId Chat ID
     * @param userId User ID requesting messages (must be participant)
     * @param limit Maximum number of messages to return
     * @return List of message data ordered by creation date (newest first), or empty if access denied
     */
    List<MessageData> getRecentMessages(Long chatId, Long userId, int limit);

    /**
     * Edit a message
     * @param messageId Message ID
     * @param senderId User ID of the sender (must match message sender)
     * @param newContent New message content
     * @return true if edited successfully, false if message not found, not owned by sender, or deleted
     */
    boolean editMessage(Long messageId, Long senderId, String newContent);

    /**
     * Delete a message (soft delete)
     * @param messageId Message ID
     * @param userId User ID requesting deletion (must be sender or chat admin/owner)
     * @return true if deleted successfully, false if message not found or insufficient permissions
     */
    boolean deleteMessage(Long messageId, Long userId);

    /**
     * Get messages sent by a user
     * @param senderId User ID
     * @param page Page number (0-based)
     * @param size Page size
     * @return List of message data sent by the user
     */
    List<MessageData> getMessagesBySender(Long senderId, int page, int size);

    /**
     * Check if user can edit a message
     * @param messageId Message ID
     * @param userId User ID
     * @return true if user can edit the message, false otherwise
     */
    boolean canUserEditMessage(Long messageId, Long userId);

    /**
     * Check if user can delete a message
     * @param messageId Message ID
     * @param userId User ID
     * @return true if user can delete the message, false otherwise
     */
    boolean canUserDeleteMessage(Long messageId, Long userId);

    // Business Rule Enforcement Methods

    /**
     * Validate that sender is an active participant before sending message
     * @param chatId Chat ID
     * @param senderId User ID of the sender
     * @return true if sender is an active participant, false otherwise
     */
    boolean validateSenderParticipation(Long chatId, Long senderId);

    /**
     * Validate that user can access messages in a chat (must be participant)
     * @param chatId Chat ID
     * @param userId User ID requesting access
     * @return true if user is a participant, false otherwise
     */
    boolean validateMessageAccess(Long chatId, Long userId);

    /**
     * Validate that message content meets business rules (not empty, length limits, etc.)
     * @param content Message content
     * @return true if content is valid, false otherwise
     */
    boolean validateMessageContent(String content);

    /**
     * Message data transfer object
     */
    record MessageData(
            Long id,
            Long chatId,
            Long senderId,
            String senderUsername,
            String content,
            String messageType,
            Boolean isEdited,
            Boolean isDeleted,
            List<FileMetadataData> fileMetadata,
            java.time.Instant createdAt,
            java.time.Instant updatedAt
    ) {}

    /**
     * File metadata data transfer object (nested in MessageData)
     */
    record FileMetadataData(
            Long id,
            String fileName,
            Long fileSize,
            String contentType,
            String fileType
    ) {}
}

