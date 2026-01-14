package com.mentra.model;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "user_preferences")
public class UserPreference {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "preference_id")
    private Long preferenceId;
    
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "theme")
    private Theme theme = Theme.LIGHT;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "font_size")
    private FontSize fontSize = FontSize.MEDIUM;
    
    @Column(name = "language")
    private String language = "en";
    
    @Column(name = "notifications_enabled")
    private Boolean notificationsEnabled = true;
    
    @Column(name = "text_to_speech_enabled")
    private Boolean textToSpeechEnabled = false;
    
    @Column(name = "high_contrast_mode")
    private Boolean highContrastMode = false;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    // Enums
    public enum Theme {
        LIGHT, DARK
    }
    
    public enum FontSize {
        SMALL, MEDIUM, LARGE
    }
    
    // Constructors
    public UserPreference() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    public UserPreference(User user) {
        this();
        this.user = user;
    }
    
    // Lifecycle callbacks
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getPreferenceId() {
        return preferenceId;
    }
    
    public void setPreferenceId(Long preferenceId) {
        this.preferenceId = preferenceId;
    }
    
    public User getUser() {
        return user;
    }
    
    public void setUser(User user) {
        this.user = user;
    }
    
    public Theme getTheme() {
        return theme;
    }
    
    public void setTheme(Theme theme) {
        this.theme = theme;
    }
    
    public FontSize getFontSize() {
        return fontSize;
    }
    
    public void setFontSize(FontSize fontSize) {
        this.fontSize = fontSize;
    }
    
    public String getLanguage() {
        return language;
    }
    
    public void setLanguage(String language) {
        this.language = language;
    }
    
    public Boolean getNotificationsEnabled() {
        return notificationsEnabled;
    }
    
    public void setNotificationsEnabled(Boolean notificationsEnabled) {
        this.notificationsEnabled = notificationsEnabled;
    }
    
    public Boolean getTextToSpeechEnabled() {
        return textToSpeechEnabled;
    }
    
    public void setTextToSpeechEnabled(Boolean textToSpeechEnabled) {
        this.textToSpeechEnabled = textToSpeechEnabled;
    }
    
    public Boolean getHighContrastMode() {
        return highContrastMode;
    }
    
    public void setHighContrastMode(Boolean highContrastMode) {
        this.highContrastMode = highContrastMode;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}