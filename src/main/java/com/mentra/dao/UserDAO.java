package com.mentra.dao;

import com.mentra.model.User;
import java.util.List;
import java.util.Optional;

public interface UserDAO extends BaseDAO<User, Long> {
    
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
     * Find users by role
     * @param role the user role
     * @return list of users with the specified role
     */
    List<User> findByRole(User.Role role);
    
    /**
     * Find active users
     * @return list of active users
     */
    List<User> findActiveUsers();
    
    /**
     * Update user last login time
     * @param userId the user ID
     */
    void updateLastLogin(Long userId);
    
    /**
     * Search users by name or email
     * @param searchTerm the search term
     * @return list of matching users
     */
    List<User> searchUsers(String searchTerm);
    
    /**
     * Get user statistics
     * @return user count by role
     */
    List<Object[]> getUserStatistics();
}