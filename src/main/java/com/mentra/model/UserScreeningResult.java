package com.mentra.model;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "user_screening_results")
public class UserScreeningResult {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "result_id")
    private Long resultId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assessment_id", nullable = false)
    private ScreeningAssessment assessment;
    
    @Column(name = "total_score", nullable = false)
    private Integer totalScore;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "severity_level", nullable = false)
    private SeverityLevel severityLevel;
    
    @Column(name = "interpretation", columnDefinition = "TEXT")
    private String interpretation;
    
    @Column(name = "recommendations", columnDefinition = "TEXT")
    private String recommendations;
    
    @Column(name = "completed_at")
    private LocalDateTime completedAt;
    
    @Column(name = "follow_up_recommended")
    private Boolean followUpRecommended = false;
    
    @Column(name = "counselor_notified")
    private Boolean counselorNotified = false;
    
    // Relationships
    @OneToMany(mappedBy = "screeningResult", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<CounselingReferral> referrals;
    
    // Enums
    public enum SeverityLevel {
        NORMAL, MILD, MODERATE, SEVERE, EXTREMELY_SEVERE
    }
    
    // Constructors
    public UserScreeningResult() {
        this.completedAt = LocalDateTime.now();
    }
    
    public UserScreeningResult(User user, ScreeningAssessment assessment, Integer totalScore, SeverityLevel severityLevel) {
        this();
        this.user = user;
        this.assessment = assessment;
        this.totalScore = totalScore;
        this.severityLevel = severityLevel;
    }
    
    // Lifecycle callbacks
    @PrePersist
    protected void onCreate() {
        this.completedAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getResultId() {
        return resultId;
    }
    
    public void setResultId(Long resultId) {
        this.resultId = resultId;
    }
    
    public User getUser() {
        return user;
    }
    
    public void setUser(User user) {
        this.user = user;
    }
    
    public ScreeningAssessment getAssessment() {
        return assessment;
    }
    
    public void setAssessment(ScreeningAssessment assessment) {
        this.assessment = assessment;
    }
    
    public Integer getTotalScore() {
        return totalScore;
    }
    
    public void setTotalScore(Integer totalScore) {
        this.totalScore = totalScore;
    }
    
    public SeverityLevel getSeverityLevel() {
        return severityLevel;
    }
    
    public void setSeverityLevel(SeverityLevel severityLevel) {
        this.severityLevel = severityLevel;
    }
    
    public String getInterpretation() {
        return interpretation;
    }
    
    public void setInterpretation(String interpretation) {
        this.interpretation = interpretation;
    }
    
    public String getRecommendations() {
        return recommendations;
    }
    
    public void setRecommendations(String recommendations) {
        this.recommendations = recommendations;
    }
    
    public LocalDateTime getCompletedAt() {
        return completedAt;
    }
    
    public void setCompletedAt(LocalDateTime completedAt) {
        this.completedAt = completedAt;
    }
    
    public Boolean getFollowUpRecommended() {
        return followUpRecommended;
    }
    
    public void setFollowUpRecommended(Boolean followUpRecommended) {
        this.followUpRecommended = followUpRecommended;
    }
    
    public Boolean getCounselorNotified() {
        return counselorNotified;
    }
    
    public void setCounselorNotified(Boolean counselorNotified) {
        this.counselorNotified = counselorNotified;
    }
    
    public List<CounselingReferral> getReferrals() {
        return referrals;
    }
    
    public void setReferrals(List<CounselingReferral> referrals) {
        this.referrals = referrals;
    }
    
    // Utility methods
    public boolean requiresFollowUp() {
        return SeverityLevel.SEVERE.equals(this.severityLevel) || 
               SeverityLevel.EXTREMELY_SEVERE.equals(this.severityLevel);
    }
    
    public boolean isHighRisk() {
        return SeverityLevel.EXTREMELY_SEVERE.equals(this.severityLevel);
    }
    
    @Override
    public String toString() {
        return "UserScreeningResult{" +
                "resultId=" + resultId +
                ", totalScore=" + totalScore +
                ", severityLevel=" + severityLevel +
                ", completedAt=" + completedAt +
                ", followUpRecommended=" + followUpRecommended +
                '}';
    }
}