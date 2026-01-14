package com.mentra.dao;

import com.mentra.model.Feedback;
import java.util.List;

public interface FeedbackDAO extends BaseDAO<Feedback, Long> {
    
    /**
     * Find feedback by user
     * @param userId the user ID
     * @return list of feedback from the user
     */
    List<Feedback> findByUserId(Long userId);
    
    /**
     * Find feedback by type
     * @param feedbackType the feedback type
     * @return list of feedback of the specified type
     */
    List<Feedback> findByType(Feedback.FeedbackType feedbackType);
    
    /**
     * Find feedback by status
     * @param status the feedback status
     * @return list of feedback with the specified status
     */
    List<Feedback> findByStatus(Feedback.Status status);
    
    /**
     * Find pending feedback
     * @return list of pending feedback
     */
    List<Feedback> findPendingFeedback();
    
    /**
     * Find feedback by priority
     * @param priority the feedback priority
     * @return list of feedback with the specified priority
     */
    List<Feedback> findByPriority(Feedback.Priority priority);
    
    /**
     * Get feedback statistics
     * @return feedback statistics by type and status
     */
    List<Object[]> getFeedbackStatistics();
    
    /**
     * Search feedback by subject or message
     * @param searchTerm the search term
     * @return list of matching feedback
     */
    List<Feedback> searchFeedback(String searchTerm);
}