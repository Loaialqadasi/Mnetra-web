package com.mentra.model;

import javax.persistence.*;
import javax.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "chatbot_messages")
public class ChatbotMessage {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "message_id")
    private Long messageId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "conversation_id", nullable = false)
    private ChatbotConversation conversation;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "sender_type", nullable = false)
    private SenderType senderType;
    
    @NotBlank(message = "Message text is required")
    @Column(name = "message_text", nullable = false, columnDefinition = "TEXT")
    private String messageText;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "message_type")
    private MessageType messageType = MessageType.TEXT;
    
    @Column(name = "intent_detected")
    private String intentDetected;
    
    @Column(name = "confidence_score", precision = 3, scale = 2)
    private BigDecimal confidenceScore;
    
    @Column(name = "response_time_ms")
    private Integer responseTimeMs;
    
    @Column(name = "sent_at")
    private LocalDateTime sentAt;
    
    // Enums
    public enum SenderType {
        USER, BOT
    }
    
    public enum MessageType {
        TEXT, QUICK_REPLY, RESOURCE_LINK, REFERRAL
    }
    
    // Constructors
    public ChatbotMessage() {
        this.sentAt = LocalDateTime.now();
    }
    
    public ChatbotMessage(ChatbotConversation conversation, SenderType senderType, String messageText) {
        this();
        this.conversation = conversation;
        this.senderType = senderType;
        this.messageText = messageText;
    }
    
    // Lifecycle callbacks
    @PrePersist
    protected void onCreate() {
        this.sentAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getMessageId() {
        return messageId;
    }
    
    public void setMessageId(Long messageId) {
        this.messageId = messageId;
    }
    
    public ChatbotConversation getConversation() {
        return conversation;
    }
    
    public void setConversation(ChatbotConversation conversation) {
        this.conversation = conversation;
    }
    
    public SenderType getSenderType() {
        return senderType;
    }
    
    public void setSenderType(SenderType senderType) {
        this.senderType = senderType;
    }
    
    public String getMessageText() {
        return messageText;
    }
    
    public void setMessageText(String messageText) {
        this.messageText = messageText;
    }
    
    public MessageType getMessageType() {
        return messageType;
    }
    
    public void setMessageType(MessageType messageType) {
        this.messageType = messageType;
    }
    
    public String getIntentDetected() {
        return intentDetected;
    }
    
    public void setIntentDetected(String intentDetected) {
        this.intentDetected = intentDetected;
    }
    
    public BigDecimal getConfidenceScore() {
        return confidenceScore;
    }
    
    public void setConfidenceScore(BigDecimal confidenceScore) {
        this.confidenceScore = confidenceScore;
    }
    
    public Integer getResponseTimeMs() {
        return responseTimeMs;
    }
    
    public void setResponseTimeMs(Integer responseTimeMs) {
        this.responseTimeMs = responseTimeMs;
    }
    
    public LocalDateTime getSentAt() {
        return sentAt;
    }
    
    public void setSentAt(LocalDateTime sentAt) {
        this.sentAt = sentAt;
    }
    
    // Utility methods
    public boolean isFromUser() {
        return SenderType.USER.equals(this.senderType);
    }
    
    public boolean isFromBot() {
        return SenderType.BOT.equals(this.senderType);
    }
    
    @Override
    public String toString() {
        return "ChatbotMessage{" +
                "messageId=" + messageId +
                ", senderType=" + senderType +
                ", messageType=" + messageType +
                ", intentDetected='" + intentDetected + '\'' +
                ", sentAt=" + sentAt +
                '}';
    }
}