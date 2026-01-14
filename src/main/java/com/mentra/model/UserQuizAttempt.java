package com.mentra.model;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "user_quiz_attempts")
public class UserQuizAttempt {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "attempt_id")
    private Long attemptId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "quiz_id", nullable = false)
    private Quiz quiz;
    
    @Column(name = "score", nullable = false)
    private Integer score;
    
    @Column(name = "total_questions", nullable = false)
    private Integer totalQuestions;
    
    @Column(name = "correct_answers", nullable = false)
    private Integer correctAnswers;
    
    @Column(name = "time_taken")
    private Integer timeTaken; // in seconds
    
    @Column(name = "completed_at")
    private LocalDateTime completedAt;
    
    @Column(name = "badge_earned")
    private Boolean badgeEarned = false;
    
    // Relationships
    @OneToMany(mappedBy = "attempt", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<UserQuizAnswer> answers;
    
    // Constructors
    public UserQuizAttempt() {
        this.completedAt = LocalDateTime.now();
    }
    
    public UserQuizAttempt(User user, Quiz quiz) {
        this();
        this.user = user;
        this.quiz = quiz;
    }
    
    // Lifecycle callbacks
    @PrePersist
    protected void onCreate() {
        this.completedAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getAttemptId() {
        return attemptId;
    }
    
    public void setAttemptId(Long attemptId) {
        this.attemptId = attemptId;
    }
    
    public User getUser() {
        return user;
    }
    
    public void setUser(User user) {
        this.user = user;
    }
    
    public Quiz getQuiz() {
        return quiz;
    }
    
    public void setQuiz(Quiz quiz) {
        this.quiz = quiz;
    }
    
    public Integer getScore() {
        return score;
    }
    
    public void setScore(Integer score) {
        this.score = score;
    }
    
    public Integer getTotalQuestions() {
        return totalQuestions;
    }
    
    public void setTotalQuestions(Integer totalQuestions) {
        this.totalQuestions = totalQuestions;
    }
    
    public Integer getCorrectAnswers() {
        return correctAnswers;
    }
    
    public void setCorrectAnswers(Integer correctAnswers) {
        this.correctAnswers = correctAnswers;
    }
    
    public Integer getTimeTaken() {
        return timeTaken;
    }
    
    public void setTimeTaken(Integer timeTaken) {
        this.timeTaken = timeTaken;
    }
    
    public LocalDateTime getCompletedAt() {
        return completedAt;
    }
    
    public void setCompletedAt(LocalDateTime completedAt) {
        this.completedAt = completedAt;
    }
    
    public Boolean getBadgeEarned() {
        return badgeEarned;
    }
    
    public void setBadgeEarned(Boolean badgeEarned) {
        this.badgeEarned = badgeEarned;
    }
    
    public List<UserQuizAnswer> getAnswers() {
        return answers;
    }
    
    public void setAnswers(List<UserQuizAnswer> answers) {
        this.answers = answers;
    }
    
    // Utility methods
    public double getPercentageScore() {
        if (totalQuestions == null || totalQuestions == 0) {
            return 0.0;
        }
        return (double) score / totalQuestions * 100;
    }
    
    public boolean isPassed(Integer passingScore) {
        return getPercentageScore() >= passingScore;
    }
    
    @Override
    public String toString() {
        return "UserQuizAttempt{" +
                "attemptId=" + attemptId +
                ", score=" + score +
                ", totalQuestions=" + totalQuestions +
                ", correctAnswers=" + correctAnswers +
                ", completedAt=" + completedAt +
                ", badgeEarned=" + badgeEarned +
                '}';
    }
}