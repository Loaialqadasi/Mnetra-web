package com.mentra.model;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "chatbot_conversations")
public class ChatbotConversation {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "conversation_id")
    private Long conversationId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @Column(name = "session_id", nullable = false)
    private String sessionId;
    
    @Column(name = "started_at")
    private LocalDateTime startedAt;
    
    @Column(name = "ended_at")
    private LocalDateTime endedAt;
    
    @Column(name = "total_messages")
    private Integer totalMessages = 0;
    
    @Column(name = "satisfaction_rating")
    private Integer satisfactionRating; // 1-5 scale
    
    @Column(name = "is_active")
    private Boolean isActive = true;
    
    // Relationships
    @OneToMany(mappedBy = "conversation", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ChatbotMessage> messages;
    
    // Constructors
    public ChatbotConversation() {
        this.startedAt = LocalDateTime.now();
    }
    
    public ChatbotConversation(User user, String sessionId) {
        this();
        this.user = user;
        this.sessionId = sessionId;
    }
    
    // Lifecycle callbacks
    @PrePersist
    protected void onCreate() {
        this.startedAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getConversationId() {
        return conversationId;
    }
    
    public void setConversationId(Long conversationId) {
        this.conversationId = conversationId;
    }
    
    public User getUser() {
        return user;
    }
    
    public void setUser(User user) {
        this.user = user;
    }
    
    public String getSessionId() {
        return sessionId;
    }
    
    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }
    
    public LocalDateTime getStartedAt() {
        return startedAt;
    }
    
    public void setStartedAt(LocalDateTime startedAt) {
        this.startedAt = startedAt;
    }
    
    public LocalDateTime getEndedAt() {
        return endedAt;
    }
    
    public void setEndedAt(LocalDateTime endedAt) {
        this.endedAt = endedAt;
    }
    
    public Integer getTotalMessages() {
        return totalMessages;
    }
    
    public void setTotalMessages(Integer totalMessages) {
        this.totalMessages = totalMessages;
    }
    
    public Integer getSatisfactionRating() {
        return satisfactionRating;
    }
    
    public void setSatisfactionRating(Integer satisfactionRating) {
        this.satisfactionRating = satisfactionRating;
    }
    
    public Boolean getIsActive() {
        return isActive;
    }
    
    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
    
    public List<ChatbotMessage> getMessages() {
        return messages;
    }
    
    public void setMessages(List<ChatbotMessage> messages) {
        this.messages = messages;
    }
    
    // Utility methods
    public void incrementMessageCount() {
        this.totalMessages = (this.totalMessages == null) ? 1 : this.totalMessages + 1;
    }
    
    public void endConversation() {
        this.endedAt = LocalDateTime.now();
        this.isActive = false;
    }
    
    @Override
    public String toString() {
        return "ChatbotConversation{" +
                "conversationId=" + conversationId +
                ", sessionId='" + sessionId + '\'' +
                ", startedAt=" + startedAt +
                ", totalMessages=" + totalMessages +
                ", isActive=" + isActive +
                '}';
    }
}