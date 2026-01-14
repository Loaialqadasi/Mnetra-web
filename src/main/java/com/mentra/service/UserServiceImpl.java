package com.mentra.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mentra.dao.UserDAO;
import com.mentra.model.User;
import com.mentra.model.UserPreference;

@Service
@Transactional
public class UserServiceImpl implements UserService {
    
    @Autowired
    private UserDAO userDAO;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public User registerUser(User user) {
        // Check if username or email already exists
        if (userDAO.existsByUsername(user.getUsername())) {
            throw new RuntimeException("Username already exists");
        }
        if (userDAO.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        
        // Encode password
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        
        // Set default role if not specified
        if (user.getRole() == null) {
            user.setRole(User.Role.STUDENT);
        }

        // Ensure the user is active by default
        if (user.getIsActive() == null) {
            user.setIsActive(true);
        }

        // Create default user preferences BEFORE save so cascade persists them
        if (user.getUserPreference() == null) {
            user.setUserPreference(new UserPreference(user));
        }
        
        // Save user (and cascaded preferences)
        return userDAO.save(user);
    }
    
    @Override
    public User authenticateUser(String username, String password) {
        User user = userDAO.findByUsername(username);
        if (user != null && passwordEncoder.matches(password, user.getPassword())) {
            userDAO.updateLastLogin(user.getUserId());
            return user;
        }
        return null;
    }
    
    @Override
    public User findByUsername(String username) {
        return userDAO.findByUsername(username);
    }
    
    @Override
    public User findByEmail(String email) {
        return userDAO.findByEmail(email);
    }
    
    @Override
    public User findById(Long userId) {
        return userDAO.findById(userId);
    }
    
    @Override
    public User updateUser(User user) {
        User existingUser = userDAO.findById(user.getUserId());
        if (existingUser == null) {
            throw new RuntimeException("User not found");
        }
        
        // Update fields (excluding password and username)
        existingUser.setFirstName(user.getFirstName());
        existingUser.setLastName(user.getLastName());
        existingUser.setEmail(user.getEmail());
        existingUser.setDateOfBirth(user.getDateOfBirth());
        existingUser.setGender(user.getGender());
        existingUser.setPhoneNumber(user.getPhoneNumber());

        // Update user preferences (personalization) if provided
        if (user.getUserPreference() != null) {
            UserPreference existingPrefs = existingUser.getUserPreference();
            if (existingPrefs == null) {
                existingPrefs = new UserPreference(existingUser);
                existingUser.setUserPreference(existingPrefs);
            }

            UserPreference incomingPrefs = user.getUserPreference();
            existingPrefs.setTheme(incomingPrefs.getTheme());
            existingPrefs.setFontSize(incomingPrefs.getFontSize());
            existingPrefs.setLanguage(incomingPrefs.getLanguage());
            existingPrefs.setNotificationsEnabled(incomingPrefs.getNotificationsEnabled());
            existingPrefs.setTextToSpeechEnabled(incomingPrefs.getTextToSpeechEnabled());
            existingPrefs.setHighContrastMode(incomingPrefs.getHighContrastMode());
        }
        
        return userDAO.update(existingUser);
    }
    
    @Override
    public boolean changePassword(Long userId, String oldPassword, String newPassword) {
        User user = userDAO.findById(userId);
        if (user == null) {
            return false;
        }
        
        // Verify old password
        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
            return false;
        }
        
        // Update password
        user.setPassword(passwordEncoder.encode(newPassword));
        userDAO.update(user);
        return true;
    }
    
    @Override
    public boolean existsByUsername(String username) {
        return userDAO.existsByUsername(username);
    }
    
    @Override
    public boolean existsByEmail(String email) {
        return userDAO.existsByEmail(email);
    }
    
    @Override
    public List<User> getAllUsers() {
        return userDAO.findActiveUsers();
    }
    
    @Override
    public List<User> searchUsers(String searchTerm) {
        return userDAO.searchUsers(searchTerm);
    }
    
    @Override
    public void deactivateUser(Long userId) {
        User user = userDAO.findById(userId);
        if (user != null) {
            user.setIsActive(false);
            userDAO.update(user);
        }
    }
    
    @Override
    public void activateUser(Long userId) {
        User user = userDAO.findById(userId);
        if (user != null) {
            user.setIsActive(true);
            userDAO.update(user);
        }
    }
}