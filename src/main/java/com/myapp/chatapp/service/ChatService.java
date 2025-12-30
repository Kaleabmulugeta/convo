package com.myapp.chatapp.service;

import java.util.List;
import java.util.Optional;

public interface ChatService {

    /**
     * Create a direct chat between two users
     * Business Rule: This method is for internal use by FriendRequestService only.
     * Direct chats should be created exclusively through FriendRequestService.acceptFriendRequestAndCreateChat()
     * to ensure proper business rule enforcement (friendship validation, duplicate prevention).
     * @param userId1 First user ID
     * @param userId2 Second user ID
     * @return The ID of the created chat, or null if chat cannot be created
     */
    Long createDirectChat(Long userId1, Long userId2);

    /**
     * Create a group chat
     * @param creatorId ID of the user creating the group
     * @param groupName Name of the group
     * @param description Group description
     * @param initialMemberIds List of user IDs to add as initial members (including creator)
     * @return The ID of the created chat, or null if chat cannot be created
     */
    Long createGroupChat(Long creatorId, String groupName, String description, List<Long> initialMemberIds);

    /**
     * Get chat by ID
     * @param chatId Chat ID
     * @return Chat data or empty if not found
     */
    Optional<ChatData> getChatById(Long chatId);

    /**
     * Get all chats for a user
     * @param userId User ID
     * @return List of chat data where user is a participant
     */
    List<ChatData> getChatsForUser(Long userId);

    /**
     * Get direct chat between two users
     * @param userId1 First user ID
     * @param userId2 Second user ID
     * @return Chat data or empty if no direct chat exists
     */
    Optional<ChatData> getDirectChat(Long userId1, Long userId2);

    /**
     * Add a participant to a group chat
     * Business Rule: Validates user participation and permissions before allowing action
     * @param chatId Chat ID (must be a group chat)
     * @param userId User ID to add
     * @param addedByUserId ID of the user adding the participant (must be active participant with admin/owner role)
     * @return true if added successfully, false if validation fails
     */
    boolean addParticipantToGroup(Long chatId, Long userId, Long addedByUserId);

    /**
     * Remove a participant from a group chat
     * Business Rule: Validates user participation and admin permissions before allowing action
     * @param chatId Chat ID (must be a group chat)
     * @param userId User ID to remove
     * @param removedByUserId ID of the user removing the participant (must be active participant with admin/owner role)
     * @return true if removed successfully, false if validation fails
     */
    boolean removeParticipantFromGroup(Long chatId, Long userId, Long removedByUserId);

    /**
     * Update group chat information
     * Business Rule: Validates user participation and admin permissions before allowing action
     * @param chatId Chat ID (must be a group chat)
     * @param groupName New group name (null to keep unchanged)
     * @param description New description (null to keep unchanged)
     * @param updatedByUserId ID of the user updating (must be active participant with admin/owner role)
     * @return true if updated successfully, false if validation fails
     */
    boolean updateGroupInfo(Long chatId, String groupName, String description, Long updatedByUserId);

    /**
     * Change participant role in a group chat
     * @param chatId Chat ID (must be a group chat)
     * @param userId User ID whose role to change
     * @param newRole New role (MEMBER, ADMIN, OWNER)
     * @param changedByUserId ID of the user changing the role (must be owner or admin)
     * @return true if changed successfully, false if chat not found, not a group, or insufficient permissions
     */
    boolean changeParticipantRole(Long chatId, Long userId, String newRole, Long changedByUserId);

    /**
     * Leave a group chat
     * @param chatId Chat ID (must be a group chat)
     * @param userId User ID leaving the group
     * @return true if left successfully, false if chat not found, not a group, or user not a participant
     */
    boolean leaveGroupChat(Long chatId, Long userId);

    /**
     * Get all participants of a chat
     * @param chatId Chat ID
     * @return List of participant data
     */
    List<ParticipantData> getChatParticipants(Long chatId);

    /**
     * Get active participants of a chat
     * @param chatId Chat ID
     * @return List of active participant data
     */
    List<ParticipantData> getActiveChatParticipants(Long chatId);

    /**
     * Check if user is a participant in a chat
     * @param chatId Chat ID
     * @param userId User ID
     * @return true if user is an active participant, false otherwise
     */
    boolean isUserParticipant(Long chatId, Long userId);

    // Business Rule Enforcement Methods

    /**
     * Validate that a user is an active participant before allowing chat actions
     * @param chatId Chat ID
     * @param userId User ID to validate
     * @return true if user is an active participant, false otherwise
     */
    boolean validateUserParticipation(Long chatId, Long userId);

    /**
     * Validate that a user has permission to perform admin actions in a group chat
     * @param chatId Chat ID (must be a group chat)
     * @param userId User ID requesting action
     * @return true if user has admin or owner role, false otherwise
     */
    boolean validateAdminPermission(Long chatId, Long userId);

    /**
     * Validate that a user has owner permission in a group chat
     * @param chatId Chat ID (must be a group chat)
     * @param userId User ID requesting action
     * @return true if user has owner role, false otherwise
     */
    boolean validateOwnerPermission(Long chatId, Long userId);

    /**
     * Validate that a chat is a group chat before allowing group-specific operations
     * @param chatId Chat ID
     * @return true if chat is a group chat, false if direct chat or not found
     */
    boolean validateGroupChat(Long chatId);

    /**
     * Validate that a user can be added to a group (not already a participant, not blocked, etc.)
     * @param chatId Chat ID
     * @param userId User ID to add
     * @return true if user can be added, false otherwise
     */
    boolean canAddUserToGroup(Long chatId, Long userId);

    /**
     * Validate that a direct chat can be created between two users
     * @param userId1 First user ID
     * @param userId2 Second user ID
     * @return true if direct chat can be created, false if already exists or invalid
     */
    boolean canCreateDirectChat(Long userId1, Long userId2);

    /**
     * Chat data transfer object
     */
    record ChatData(
            Long id,
            String chatType,
            Long groupId,
            String groupName,
            String groupDescription,
            java.time.Instant createdAt,
            java.time.Instant updatedAt
    ) {}

    /**
     * Participant data transfer object
     */
    record ParticipantData(
            Long id,
            Long userId,
            String username,
            String role,
            Boolean isActive,
            java.time.Instant joinedAt
    ) {}
}

