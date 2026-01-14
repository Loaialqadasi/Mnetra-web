package com.mentra.dao;

import com.mentra.model.Quiz;
import java.util.List;

public interface QuizDAO extends BaseDAO<Quiz, Long> {
    
    /**
     * Find quizzes by category
     * @param category the quiz category
     * @return list of quizzes in the category
     */
    List<Quiz> findByCategory(String category);
    
    /**
     * Find quizzes by difficulty level
     * @param difficultyLevel the difficulty level
     * @return list of quizzes with the specified difficulty
     */
    List<Quiz> findByDifficultyLevel(Quiz.DifficultyLevel difficultyLevel);
    
    /**
     * Find active quizzes
     * @return list of active quizzes
     */
    List<Quiz> findActiveQuizzes();
    
    /**
     * Search quizzes by title or description
     * @param searchTerm the search term
     * @return list of matching quizzes
     */
    List<Quiz> searchQuizzes(String searchTerm);
    
    /**
     * Get all categories
     * @return list of distinct categories
     */
    List<String> getAllCategories();
    
    /**
     * Find quizzes with their questions
     * @param quizId the quiz ID
     * @return quiz with questions loaded
     */
    Quiz findWithQuestions(Long quizId);
    
    /**
     * Get quiz statistics
     * @return quiz statistics
     */
    List<Object[]> getQuizStatistics();
}