package com.mentra.model;

import javax.persistence.*;
import javax.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "screening_scale_options")
public class ScreeningScaleOption {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "option_id")
    private Long optionId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id", nullable = false)
    private ScreeningQuestion question;
    
    @NotBlank(message = "Option text is required")
    @Size(max = 200, message = "Option text must not exceed 200 characters")
    @Column(name = "option_text", nullable = false)
    private String optionText;
    
    @Column(name = "option_value", nullable = false)
    private Integer optionValue;
    
    @Column(name = "option_order", nullable = false)
    private Integer optionOrder;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    // Constructors
    public ScreeningScaleOption() {
        this.createdAt = LocalDateTime.now();
    }
    
    public ScreeningScaleOption(ScreeningQuestion question, String optionText, Integer optionValue, Integer optionOrder) {
        this();
        this.question = question;
        this.optionText = optionText;
        this.optionValue = optionValue;
        this.optionOrder = optionOrder;
    }
    
    // Lifecycle callbacks
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getOptionId() {
        return optionId;
    }
    
    public void setOptionId(Long optionId) {
        this.optionId = optionId;
    }
    
    public ScreeningQuestion getQuestion() {
        return question;
    }
    
    public void setQuestion(ScreeningQuestion question) {
        this.question = question;
    }
    
    public String getOptionText() {
        return optionText;
    }
    
    public void setOptionText(String optionText) {
        this.optionText = optionText;
    }
    
    public Integer getOptionValue() {
        return optionValue;
    }
    
    public void setOptionValue(Integer optionValue) {
        this.optionValue = optionValue;
    }
    
    public Integer getOptionOrder() {
        return optionOrder;
    }
    
    public void setOptionOrder(Integer optionOrder) {
        this.optionOrder = optionOrder;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    @Override
    public String toString() {
        return "ScreeningScaleOption{" +
                "optionId=" + optionId +
                ", optionText='" + optionText + '\'' +
                ", optionValue=" + optionValue +
                ", optionOrder=" + optionOrder +
                '}';
    }
}