package com.mentra.model;

import javax.persistence.*;
import javax.validation.constraints.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "screening_assessments")
public class ScreeningAssessment {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "assessment_id")
    private Long assessmentId;
    
    @NotBlank(message = "Assessment name is required")
    @Size(max = 100, message = "Name must not exceed 100 characters")
    @Column(name = "name", nullable = false)
    private String name;
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "assessment_type", nullable = false)
    private AssessmentType assessmentType;
    
    @Column(name = "total_questions", nullable = false)
    private Integer totalQuestions;
    
    @Column(name = "scoring_method", columnDefinition = "TEXT")
    private String scoringMethod;
    
    @Column(name = "interpretation_guide", columnDefinition = "TEXT")
    private String interpretationGuide;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    private User createdBy;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @Column(name = "is_active")
    private Boolean isActive = true;
    
    // Relationships
    @OneToMany(mappedBy = "assessment", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ScreeningQuestion> questions;
    
    @OneToMany(mappedBy = "assessment", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<UserScreeningResult> results;
    
    // Enums
    public enum AssessmentType {
        DASS21, PHQ9, GAD7, CUSTOM
    }
    
    // Constructors
    public ScreeningAssessment() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    public ScreeningAssessment(String name, AssessmentType assessmentType, Integer totalQuestions) {
        this();
        this.name = name;
        this.assessmentType = assessmentType;
        this.totalQuestions = totalQuestions;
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
    public Long getAssessmentId() {
        return assessmentId;
    }
    
    public void setAssessmentId(Long assessmentId) {
        this.assessmentId = assessmentId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public AssessmentType getAssessmentType() {
        return assessmentType;
    }
    
    public void setAssessmentType(AssessmentType assessmentType) {
        this.assessmentType = assessmentType;
    }
    
    public Integer getTotalQuestions() {
        return totalQuestions;
    }
    
    public void setTotalQuestions(Integer totalQuestions) {
        this.totalQuestions = totalQuestions;
    }
    
    public String getScoringMethod() {
        return scoringMethod;
    }
    
    public void setScoringMethod(String scoringMethod) {
        this.scoringMethod = scoringMethod;
    }
    
    public String getInterpretationGuide() {
        return interpretationGuide;
    }
    
    public void setInterpretationGuide(String interpretationGuide) {
        this.interpretationGuide = interpretationGuide;
    }
    
    public User getCreatedBy() {
        return createdBy;
    }
    
    public void setCreatedBy(User createdBy) {
        this.createdBy = createdBy;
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
    
    public Boolean getIsActive() {
        return isActive;
    }
    
    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
    
    public List<ScreeningQuestion> getQuestions() {
        return questions;
    }
    
    public void setQuestions(List<ScreeningQuestion> questions) {
        this.questions = questions;
    }
    
    public List<UserScreeningResult> getResults() {
        return results;
    }
    
    public void setResults(List<UserScreeningResult> results) {
        this.results = results;
    }
    
    @Override
    public String toString() {
        return "ScreeningAssessment{" +
                "assessmentId=" + assessmentId +
                ", name='" + name + '\'' +
                ", assessmentType=" + assessmentType +
                ", totalQuestions=" + totalQuestions +
                ", isActive=" + isActive +
                '}';
    }
}