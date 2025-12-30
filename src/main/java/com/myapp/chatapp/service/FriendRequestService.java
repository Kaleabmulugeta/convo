package com.myapp.chatapp.service;

import java.util.List;

public interface FriendRequestService {

    /**
     * Send a friend request
     * Business Rule: Prevents duplicate pending requests between same users
     * @param senderId ID of the user sending the request
     * @param receiverId ID of the user receiving the request
     * @return The ID of the created friend request, or null if request cannot be created (duplicate exists or users already friends)
     */
    Long sendFriendRequest(Long senderId, Long receiverId);

    /**
     * Accept a friend request and create a direct chat
     * Business Rule: This is the ONLY entry point for creating private (direct) chats.
     * Automatically creates a direct chat between the two users upon acceptance.
     * Delegates chat creation to ChatService after validating friendship.
     * @param requestId Friend request ID
     * @param receiverId ID of the user accepting (must be the receiver)
     * @return The ID of the created direct chat, or null if acceptance failed
     */
    Long acceptFriendRequestAndCreateChat(Long requestId, Long receiverId);

    /**
     * Reject a friend request
     * @param requestId Friend request ID
     * @param receiverId ID of the user rejecting (must be the receiver)
     * @return true if rejected successfully, false if request not found or invalid
     */
    boolean rejectFriendRequest(Long requestId, Long receiverId);

    /**
     * Cancel a friend request (by sender)
     * @param requestId Friend request ID
     * @param senderId ID of the user canceling (must be the sender)
     * @return true if cancelled successfully, false if request not found or invalid
     */
    boolean cancelFriendRequest(Long requestId, Long senderId);

    /**
     * Get all pending friend requests received by a user
     * @param userId User ID
     * @return List of pending friend request data
     */
    List<FriendRequestData> getPendingRequestsReceived(Long userId);

    /**
     * Get all pending friend requests sent by a user
     * @param userId User ID
     * @return List of pending friend request data
     */
    List<FriendRequestData> getPendingRequestsSent(Long userId);

    /**
     * Get all friend requests (any status) for a user
     * @param userId User ID
     * @return List of all friend request data where user is sender or receiver
     */
    List<FriendRequestData> getAllRequestsForUser(Long userId);

    /**
     * Get friend request by ID
     * @param requestId Friend request ID
     * @return Friend request data or null if not found
     */
    FriendRequestData getFriendRequestById(Long requestId);

    /**
     * Check if a friend request exists between two users
     * @param userId1 First user ID
     * @param userId2 Second user ID
     * @return true if any request exists (any status), false otherwise
     */
    boolean friendRequestExists(Long userId1, Long userId2);

    /**
     * Get accepted friend requests for a user (friends list)
     * @param userId User ID
     * @return List of friend IDs who have accepted requests with this user
     */
    List<Long> getFriendsList(Long userId);

    // Business Rule Enforcement Methods

    /**
     * Check if a pending friend request already exists between two users
     * Prevents duplicate pending requests
     * @param senderId Sender user ID
     * @param receiverId Receiver user ID
     * @return true if a pending request already exists, false otherwise
     */
    boolean hasPendingRequest(Long senderId, Long receiverId);

    /**
     * Check if users are already friends (have accepted request)
     * @param userId1 First user ID
     * @param userId2 Second user ID
     * @return true if users are already friends, false otherwise
     */
    boolean areUsersFriends(Long userId1, Long userId2);

    /**
     * Validate that accepting a friend request will create a direct chat
     * This method enforces the business rule that accepting a request triggers chat creation
     * @param requestId Friend request ID
     * @param receiverId ID of the user accepting
     * @return true if acceptance is valid and will create chat, false otherwise
     */
    boolean canAcceptAndCreateChat(Long requestId, Long receiverId);

    /**
     * Friend request data transfer object
     */
    record FriendRequestData(
            Long id,
            Long senderId,
            String senderUsername,
            Long receiverId,
            String receiverUsername,
            String status,
            java.time.Instant createdAt,
            java.time.Instant updatedAt
    ) {}
}

