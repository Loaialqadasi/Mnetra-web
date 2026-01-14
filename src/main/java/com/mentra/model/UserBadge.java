package com.mentra.model;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "user_badges")
public class UserBadge {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "badge_id")
    private Long badgeId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @Column(name = "badge_name", nullable = false)
    private String badgeName;
    
    @Column(name = "badge_description", columnDefinition = "TEXT")
    private String badgeDescription;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "badge_type", nullable = false)
    private BadgeType badgeType;
    
    @Column(name = "points_earned")
    private Integer pointsEarned = 0;
    
    @Column(name = "earned_at")
    private LocalDateTime earnedAt;
    
    @Column(name = "related_id")
    private Long relatedId; // ID of related achievement (quiz_id, resource_id, etc.)
    
    // Enums
    public enum BadgeType {
        QUIZ_COMPLETION, LEARNING_STREAK, RESOURCE_EXPLORER, FEEDBACK_CONTRIBUTOR, SCREENING_PARTICIPANT
    }
    
    // Constructors
    public UserBadge() {
        this.earnedAt = LocalDateTime.now();
    }
    
    public UserBadge(User user, String badgeName, BadgeType badgeType, Integer pointsEarned) {
        this();
        this.user = user;
        this.badgeName = badgeName;
        this.badgeType = badgeType;
        this.pointsEarned = pointsEarned;
    }
    
    // Lifecycle callbacks
    @PrePersist
    protected void onCreate() {
        this.earnedAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getBadgeId() {
        return badgeId;
    }
    
    public void setBadgeId(Long badgeId) {
        this.badgeId = badgeId;
    }
    
    public User getUser() {
        return user;
    }
    
    public void setUser(User user) {
        this.user = user;
    }
    
    public String getBadgeName() {
        return badgeName;
    }
    
    public void setBadgeName(String badgeName) {
        this.badgeName = badgeName;
    }
    
    public String getBadgeDescription() {
        return badgeDescription;
    }
    
    public void setBadgeDescription(String badgeDescription) {
        this.badgeDescription = badgeDescription;
    }
    
    public BadgeType getBadgeType() {
        return badgeType;
    }
    
    public void setBadgeType(BadgeType badgeType) {
        this.badgeType = badgeType;
    }
    
    public Integer getPointsEarned() {
        return pointsEarned;
    }
    
    public void setPointsEarned(Integer pointsEarned) {
        this.pointsEarned = pointsEarned;
    }
    
    public LocalDateTime getEarnedAt() {
        return earnedAt;
    }
    
    public void setEarnedAt(LocalDateTime earnedAt) {
        this.earnedAt = earnedAt;
    }
    
    public Long getRelatedId() {
        return relatedId;
    }
    
    public void setRelatedId(Long relatedId) {
        this.relatedId = relatedId;
    }
    
    @Override
    public String toString() {
        return "UserBadge{" +
                "badgeId=" + badgeId +
                ", badgeName='" + badgeName + '\'' +
                ", badgeType=" + badgeType +
                ", pointsEarned=" + pointsEarned +
                ", earnedAt=" + earnedAt +
                '}';
    }
}