package com.myapp.chatapp.service;

import java.util.Optional;

public interface UserSettingsService {

    /**
     * Get user settings by user ID
     * @param userId User ID
     * @return User settings or empty if not found
     */
    Optional<UserSettingsData> getSettingsByUserId(Long userId);

    /**
     * Create default settings for a user
     * Business Rule: Validates user exists and settings don't already exist
     * @param userId User ID (must exist and be active)
     * @return true if created successfully, false if validation fails
     */
    boolean createDefaultSettings(Long userId);

    /**
     * Update user theme preference
     * @param userId User ID
     * @param theme Theme name
     * @return true if updated successfully, false if user not found
     */
    boolean updateTheme(Long userId, String theme);

    /**
     * Update notification settings
     * @param userId User ID
     * @param notificationsEnabled Enable/disable notifications
     * @return true if updated successfully, false if user not found
     */
    boolean updateNotificationSettings(Long userId, boolean notificationsEnabled);

    /**
     * Update sound settings
     * @param userId User ID
     * @param soundEnabled Enable/disable sounds
     * @return true if updated successfully, false if user not found
     */
    boolean updateSoundSettings(Long userId, boolean soundEnabled);

    /**
     * Update status visibility preference
     * @param userId User ID
     * @param statusVisibility Status visibility setting
     * @return true if updated successfully, false if user not found
     */
    boolean updateStatusVisibility(Long userId, String statusVisibility);

    /**
     * Update all user settings at once
     * @param userId User ID
     * @param theme Theme name (null to keep unchanged)
     * @param notificationsEnabled Notification enabled flag (null to keep unchanged)
     * @param soundEnabled Sound enabled flag (null to keep unchanged)
     * @param statusVisibility Status visibility (null to keep unchanged)
     * @return true if updated successfully, false if user not found
     */
    boolean updateSettings(Long userId, String theme, Boolean notificationsEnabled, Boolean soundEnabled, String statusVisibility);

    // Business Rule Enforcement Methods

    /**
     * Validate that user exists before allowing settings operations
     * @param userId User ID
     * @return true if user exists, false otherwise
     */
    boolean validateUserExists(Long userId);

    /**
     * Validate theme value is allowed
     * @param theme Theme name
     * @return true if theme is valid, false otherwise
     */
    boolean validateTheme(String theme);

    /**
     * Validate status visibility value is allowed
     * @param statusVisibility Status visibility setting
     * @return true if status visibility is valid, false otherwise
     */
    boolean validateStatusVisibility(String statusVisibility);

    /**
     * User settings data transfer object
     */
    record UserSettingsData(
            Long id,
            Long userId,
            String theme,
            Boolean notificationsEnabled,
            Boolean soundEnabled,
            String statusVisibility,
            java.time.Instant createdAt,
            java.time.Instant updatedAt
    ) {}
}

