package com.mentra.dao;

import com.mentra.model.Feedback;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class FeedbackDAOImpl extends BaseDAOImpl<Feedback, Long> implements FeedbackDAO {
    
    @Override
    public List<Feedback> findByUserId(Long userId) {
        String hql = "FROM Feedback f WHERE f.user.userId = :userId ORDER BY f.createdAt DESC";
        Query<Feedback> query = getCurrentSession().createQuery(hql, Feedback.class);
        query.setParameter("userId", userId);
        return query.getResultList();
    }
    
    @Override
    public List<Feedback> findByType(Feedback.FeedbackType feedbackType) {
        String hql = "FROM Feedback f WHERE f.feedbackType = :feedbackType ORDER BY f.createdAt DESC";
        Query<Feedback> query = getCurrentSession().createQuery(hql, Feedback.class);
        query.setParameter("feedbackType", feedbackType);
        return query.getResultList();
    }
    
    @Override
    public List<Feedback> findByStatus(Feedback.Status status) {
        String hql = "FROM Feedback f WHERE f.status = :status ORDER BY f.createdAt DESC";
        Query<Feedback> query = getCurrentSession().createQuery(hql, Feedback.class);
        query.setParameter("status", status);
        return query.getResultList();
    }
    
    @Override
    public List<Feedback> findPendingFeedback() {
        String hql = "FROM Feedback f WHERE f.status = :status ORDER BY f.priority DESC, f.createdAt ASC";
        Query<Feedback> query = getCurrentSession().createQuery(hql, Feedback.class);
        query.setParameter("status", Feedback.Status.PENDING);
        return query.getResultList();
    }
    
    @Override
    public List<Feedback> findByPriority(Feedback.Priority priority) {
        String hql = "FROM Feedback f WHERE f.priority = :priority ORDER BY f.createdAt DESC";
        Query<Feedback> query = getCurrentSession().createQuery(hql, Feedback.class);
        query.setParameter("priority", priority);
        return query.getResultList();
    }
    
    @Override
    public List<Object[]> getFeedbackStatistics() {
        String hql = "SELECT f.feedbackType, f.status, COUNT(f) " +
                    "FROM Feedback f " +
                    "GROUP BY f.feedbackType, f.status " +
                    "ORDER BY f.feedbackType, f.status";
        Query<Object[]> query = getCurrentSession().createQuery(hql, Object[].class);
        return query.getResultList();
    }
    
    @Override
    public List<Feedback> searchFeedback(String searchTerm) {
        String hql = "FROM Feedback f WHERE " +
                    "(LOWER(f.subject) LIKE LOWER(:searchTerm) OR " +
                    "LOWER(f.message) LIKE LOWER(:searchTerm)) " +
                    "ORDER BY f.createdAt DESC";
        Query<Feedback> query = getCurrentSession().createQuery(hql, Feedback.class);
        query.setParameter("searchTerm", "%" + searchTerm + "%");
        return query.getResultList();
    }
}