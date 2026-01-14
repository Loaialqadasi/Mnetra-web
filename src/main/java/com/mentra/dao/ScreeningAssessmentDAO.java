package com.mentra.dao;

import com.mentra.model.ScreeningAssessment;
import java.util.List;

public interface ScreeningAssessmentDAO extends BaseDAO<ScreeningAssessment, Long> {
    
    /**
     * Find assessments by type
     * @param assessmentType the assessment type
     * @return list of assessments of the specified type
     */
    List<ScreeningAssessment> findByType(ScreeningAssessment.AssessmentType assessmentType);
    
    /**
     * Find active assessments
     * @return list of active assessments
     */
    List<ScreeningAssessment> findActiveAssessments();
    
    /**
     * Find assessment with questions
     * @param assessmentId the assessment ID
     * @return assessment with questions loaded
     */
    ScreeningAssessment findWithQuestions(Long assessmentId);
    
    /**
     * Search assessments by name or description
     * @param searchTerm the search term
     * @return list of matching assessments
     */
    List<ScreeningAssessment> searchAssessments(String searchTerm);
}