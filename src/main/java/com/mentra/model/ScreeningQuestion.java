package com.mentra.model;

import javax.persistence.*;
import javax.validation.constraints.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "screening_questions")
public class ScreeningQuestion {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "question_id")
    private Long questionId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assessment_id", nullable = false)
    private ScreeningAssessment assessment;
    
    @NotBlank(message = "Question text is required")
    @Column(name = "question_text", nullable = false, columnDefinition = "TEXT")
    private String questionText;
    
    @Column(name = "question_order", nullable = false)
    private Integer questionOrder;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "scale_type")
    private ScaleType scaleType = ScaleType.LIKERT_4;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    // Relationships
    @OneToMany(mappedBy = "question", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ScreeningScaleOption> scaleOptions;
    
    // Enums
    public enum ScaleType {
        LIKERT_4, LIKERT_5, YES_NO, FREQUENCY
    }
    
    // Constructors
    public ScreeningQuestion() {
        this.createdAt = LocalDateTime.now();
    }
    
    public ScreeningQuestion(ScreeningAssessment assessment, String questionText, Integer questionOrder) {
        this();
        this.assessment = assessment;
        this.questionText = questionText;
        this.questionOrder = questionOrder;
    }
    
    // Lifecycle callbacks
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getQuestionId() {
        return questionId;
    }
    
    public void setQuestionId(Long questionId) {
        this.questionId = questionId;
    }
    
    public ScreeningAssessment getAssessment() {
        return assessment;
    }
    
    public void setAssessment(ScreeningAssessment assessment) {
        this.assessment = assessment;
    }
    
    public String getQuestionText() {
        return questionText;
    }
    
    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }
    
    public Integer getQuestionOrder() {
        return questionOrder;
    }
    
    public void setQuestionOrder(Integer questionOrder) {
        this.questionOrder = questionOrder;
    }
    
    public ScaleType getScaleType() {
        return scaleType;
    }
    
    public void setScaleType(ScaleType scaleType) {
        this.scaleType = scaleType;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public List<ScreeningScaleOption> getScaleOptions() {
        return scaleOptions;
    }
    
    public void setScaleOptions(List<ScreeningScaleOption> scaleOptions) {
        this.scaleOptions = scaleOptions;
    }
    
    @Override
    public String toString() {
        return "ScreeningQuestion{" +
                "questionId=" + questionId +
                ", questionText='" + questionText + '\'' +
                ", questionOrder=" + questionOrder +
                ", scaleType=" + scaleType +
                '}';
    }
}