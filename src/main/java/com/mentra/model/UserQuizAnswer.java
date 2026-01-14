package com.mentra.model;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "user_quiz_answers")
public class UserQuizAnswer {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "answer_id")
    private Long answerId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "attempt_id", nullable = false)
    private UserQuizAttempt attempt;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id", nullable = false)
    private QuizQuestion question;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "selected_option_id")
    private QuizAnswerOption selectedOption;
    
    @Column(name = "is_correct")
    private Boolean isCorrect = false;
    
    @Column(name = "answered_at")
    private LocalDateTime answeredAt;
    
    // Constructors
    public UserQuizAnswer() {
        this.answeredAt = LocalDateTime.now();
    }
    
    public UserQuizAnswer(UserQuizAttempt attempt, QuizQuestion question, QuizAnswerOption selectedOption) {
        this();
        this.attempt = attempt;
        this.question = question;
        this.selectedOption = selectedOption;
        this.isCorrect = selectedOption != null ? selectedOption.getIsCorrect() : false;
    }
    
    // Lifecycle callbacks
    @PrePersist
    protected void onCreate() {
        this.answeredAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getAnswerId() {
        return answerId;
    }
    
    public void setAnswerId(Long answerId) {
        this.answerId = answerId;
    }
    
    public UserQuizAttempt getAttempt() {
        return attempt;
    }
    
    public void setAttempt(UserQuizAttempt attempt) {
        this.attempt = attempt;
    }
    
    public QuizQuestion getQuestion() {
        return question;
    }
    
    public void setQuestion(QuizQuestion question) {
        this.question = question;
    }
    
    public QuizAnswerOption getSelectedOption() {
        return selectedOption;
    }
    
    public void setSelectedOption(QuizAnswerOption selectedOption) {
        this.selectedOption = selectedOption;
        this.isCorrect = selectedOption != null ? selectedOption.getIsCorrect() : false;
    }
    
    public Boolean getIsCorrect() {
        return isCorrect;
    }
    
    public void setIsCorrect(Boolean isCorrect) {
        this.isCorrect = isCorrect;
    }
    
    public LocalDateTime getAnsweredAt() {
        return answeredAt;
    }
    
    public void setAnsweredAt(LocalDateTime answeredAt) {
        this.answeredAt = answeredAt;
    }
    
    @Override
    public String toString() {
        return "UserQuizAnswer{" +
                "answerId=" + answerId +
                ", isCorrect=" + isCorrect +
                ", answeredAt=" + answeredAt +
                '}';
    }
}