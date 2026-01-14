package com.mentra.service;

import com.mentra.model.User;
import java.util.List;

public interface UserService {
    
    /**
     * Register a new user
     * @param user the user to register
     * @return the registered user
     */
    User registerUser(User user);
    
    /**
     * Authenticate user login
     * @param username the username
     * @param password the password
     * @return the authenticated user or null if invalid
     */
    User authenticateUser(String username, String password);
    
    /**
     * Find user by username
     * @param username the username
     * @return user if found, null otherwise
     */
    User findByUsername(String username);
    
    /**
     * Find user by email
     * @param email the email address
     * @return user if found, null otherwise
     */
    User findByEmail(String email);
    
    /**
     * Find user by ID
     * @param userId the user ID
     * @return user if found, null otherwise
     */
    User findById(Long userId);
    
    /**
     * Update user profile
     * @param user the user to update
     * @return the updated user
     */
    User updateUser(User user);
    
    /**
     * Change user password
     * @param userId the user ID
     * @param oldPassword the current password
     * @param newPassword the new password
     * @return true if password changed successfully
     */
    boolean changePassword(Long userId, String oldPassword, String newPassword);
    
    /**
     * Check if username exists
     * @param username the username to check
     * @return true if exists, false otherwise
     */
    boolean existsByUsername(String username);
    
    /**
     * Check if email exists
     * @param email the email to check
     * @return true if exists, false otherwise
     */
    boolean existsByEmail(String email);
    
    /**
     * Get all users
     * @return list of all users
     */
    List<User> getAllUsers();
    
    /**
     * Search users
     * @param searchTerm the search term
     * @return list of matching users
     */
    List<User> searchUsers(String searchTerm);
    
    /**
     * Deactivate user account
     * @param userId the user ID
     */
    void deactivateUser(Long userId);
    
    /**
     * Activate user account
     * @param userId the user ID
     */
    void activateUser(Long userId);
}