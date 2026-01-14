package com.mentra.dao;

import java.util.List;

import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import com.mentra.model.ScreeningAssessment;

@Repository
public class ScreeningAssessmentDAOImpl extends BaseDAOImpl<ScreeningAssessment, Long> implements ScreeningAssessmentDAO {
    
    @Override
    public List<ScreeningAssessment> findByType(ScreeningAssessment.AssessmentType assessmentType) {
        String hql = "FROM ScreeningAssessment sa WHERE sa.assessmentType = :assessmentType AND sa.isActive = true ORDER BY sa.createdAt DESC";
        Query<ScreeningAssessment> query = getCurrentSession().createQuery(hql, ScreeningAssessment.class);
        query.setParameter("assessmentType", assessmentType);
        return query.getResultList();
    }
    
    @Override
    public List<ScreeningAssessment> findActiveAssessments() {
        String hql = "FROM ScreeningAssessment sa WHERE sa.isActive = true ORDER BY sa.createdAt DESC";
        Query<ScreeningAssessment> query = getCurrentSession().createQuery(hql, ScreeningAssessment.class);
        return query.getResultList();
    }
    
    @Override
    public ScreeningAssessment findWithQuestions(Long assessmentId) {
        String hql = "SELECT DISTINCT sa FROM ScreeningAssessment sa " +
                "LEFT JOIN FETCH sa.questions sq " +
                "LEFT JOIN FETCH sq.scaleOptions " +
                "WHERE sa.assessmentId = :assessmentId AND sa.isActive = true";
        Query<ScreeningAssessment> query = getCurrentSession().createQuery(hql, ScreeningAssessment.class);
        query.setParameter("assessmentId", assessmentId);
        return query.uniqueResult();
    }
    
    @Override
    public List<ScreeningAssessment> searchAssessments(String searchTerm) {
        String hql = "FROM ScreeningAssessment sa WHERE sa.isActive = true AND " +
                    "(LOWER(sa.name) LIKE LOWER(:searchTerm) OR " +
                    "LOWER(sa.description) LIKE LOWER(:searchTerm)) " +
                    "ORDER BY sa.createdAt DESC";
        Query<ScreeningAssessment> query = getCurrentSession().createQuery(hql, ScreeningAssessment.class);
        query.setParameter("searchTerm", "%" + searchTerm + "%");
        return query.getResultList();
    }
}