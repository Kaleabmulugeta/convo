package com.myapp.chatapp.service;

import java.util.List;
import java.util.Optional;

public interface UserService {

    /**
     * Create a new user account
     * Business Rule: Validates username and email uniqueness before creation
     * @param username Unique username (must not exist)
     * @param email Unique email address (must not exist)
     * @param password User password (should be hashed)
     * @param firstName User's first name
     * @param lastName User's last name
     * @return The ID of the created user, or null if validation fails
     */
    Long createUser(String username, String email, String password, String firstName, String lastName);

    /**
     * Get user by ID
     * @param userId User ID
     * @return User data or empty if not found
     */
    Optional<UserData> getUserById(Long userId);

    /**
     * Get user by username
     * @param username Username
     * @return User data or empty if not found
     */
    Optional<UserData> getUserByUsername(String username);

    /**
     * Get user by email
     * @param email Email address
     * @return User data or empty if not found
     */
    Optional<UserData> getUserByEmail(String email);

    /**
     * Update user profile information
     * @param userId User ID
     * @param firstName New first name (null to keep unchanged)
     * @param lastName New last name (null to keep unchanged)
     * @return true if updated successfully, false if user not found
     */
    boolean updateUserProfile(Long userId, String firstName, String lastName);

    /**
     * Update user password
     * @param userId User ID
     * @param newPassword New password (should be hashed)
     * @return true if updated successfully, false if user not found
     */
    boolean updatePassword(Long userId, String newPassword);

    /**
     * Activate or deactivate a user account
     * @param userId User ID
     * @param isActive true to activate, false to deactivate
     * @return true if updated successfully, false if user not found
     */
    boolean setUserActiveStatus(Long userId, boolean isActive);

    /**
     * Check if username is available
     * @param username Username to check
     * @return true if available, false if already taken
     */
    boolean isUsernameAvailable(String username);

    /**
     * Check if email is available
     * @param email Email to check
     * @return true if available, false if already taken
     */
    boolean isEmailAvailable(String email);

    /**
     * Get all active users
     * @return List of active user data
     */
    List<UserData> getActiveUsers();

    // Business Rule Enforcement Methods

    /**
     * Validate username meets business rules (format, length, etc.)
     * @param username Username to validate
     * @return true if username is valid, false otherwise
     */
    boolean validateUsernameFormat(String username);

    /**
     * Validate email meets business rules (format, etc.)
     * @param email Email to validate
     * @return true if email is valid, false otherwise
     */
    boolean validateEmailFormat(String email);

    /**
     * Validate password meets business rules (strength, length, etc.)
     * @param password Password to validate
     * @return true if password is valid, false otherwise
     */
    boolean validatePasswordStrength(String password);

    /**
     * Validate that user exists and is active before allowing operations
     * @param userId User ID
     * @return true if user exists and is active, false otherwise
     */
    boolean validateUserExistsAndActive(Long userId);

    /**
     * User data transfer object
     */
    record UserData(
            Long id,
            String username,
            String email,
            String firstName,
            String lastName,
            Boolean isActive,
            java.time.Instant createdAt
    ) {}
}

