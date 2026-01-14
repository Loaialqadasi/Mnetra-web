package com.mentra.model;

import javax.persistence.*;
import javax.validation.constraints.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "quiz_questions")
public class QuizQuestion {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "question_id")
    private Long questionId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "quiz_id", nullable = false)
    private Quiz quiz;
    
    @NotBlank(message = "Question text is required")
    @Column(name = "question_text", nullable = false, columnDefinition = "TEXT")
    private String questionText;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "question_type")
    private QuestionType questionType = QuestionType.MULTIPLE_CHOICE;
    
    @Column(name = "question_order", nullable = false)
    private Integer questionOrder;
    
    @Column(name = "points")
    private Integer points = 1;
    
    @Column(name = "explanation", columnDefinition = "TEXT")
    private String explanation;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    // Relationships
    @OneToMany(mappedBy = "question", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<QuizAnswerOption> answerOptions;
    
    @OneToMany(mappedBy = "question", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<UserQuizAnswer> userAnswers;
    
    // Enums
    public enum QuestionType {
        MULTIPLE_CHOICE, TRUE_FALSE, SINGLE_CHOICE
    }
    
    // Constructors
    public QuizQuestion() {
        this.createdAt = LocalDateTime.now();
    }
    
    public QuizQuestion(Quiz quiz, String questionText, Integer questionOrder) {
        this();
        this.quiz = quiz;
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
    
    public Quiz getQuiz() {
        return quiz;
    }
    
    public void setQuiz(Quiz quiz) {
        this.quiz = quiz;
    }
    
    public String getQuestionText() {
        return questionText;
    }
    
    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }
    
    public QuestionType getQuestionType() {
        return questionType;
    }
    
    public void setQuestionType(QuestionType questionType) {
        this.questionType = questionType;
    }
    
    public Integer getQuestionOrder() {
        return questionOrder;
    }
    
    public void setQuestionOrder(Integer questionOrder) {
        this.questionOrder = questionOrder;
    }
    
    public Integer getPoints() {
        return points;
    }
    
    public void setPoints(Integer points) {
        this.points = points;
    }
    
    public String getExplanation() {
        return explanation;
    }
    
    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public List<QuizAnswerOption> getAnswerOptions() {
        return answerOptions;
    }
    
    public void setAnswerOptions(List<QuizAnswerOption> answerOptions) {
        this.answerOptions = answerOptions;
    }
    
    public List<UserQuizAnswer> getUserAnswers() {
        return userAnswers;
    }
    
    public void setUserAnswers(List<UserQuizAnswer> userAnswers) {
        this.userAnswers = userAnswers;
    }
    
    @Override
    public String toString() {
        return "QuizQuestion{" +
                "questionId=" + questionId +
                ", questionText='" + questionText + '\'' +
                ", questionType=" + questionType +
                ", questionOrder=" + questionOrder +
                ", points=" + points +
                '}';
    }
}