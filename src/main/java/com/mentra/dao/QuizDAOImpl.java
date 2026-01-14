package com.mentra.dao;

import java.util.List;

import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import com.mentra.model.Quiz;

@Repository
public class QuizDAOImpl extends BaseDAOImpl<Quiz, Long> implements QuizDAO {
    
    @Override
    public List<Quiz> findByCategory(String category) {
        String hql = "FROM Quiz q WHERE q.category = :category AND q.isActive = true ORDER BY q.createdAt DESC";
        Query<Quiz> query = getCurrentSession().createQuery(hql, Quiz.class);
        query.setParameter("category", category);
        return query.getResultList();
    }
    
    @Override
    public List<Quiz> findByDifficultyLevel(Quiz.DifficultyLevel difficultyLevel) {
        String hql = "FROM Quiz q WHERE q.difficultyLevel = :difficultyLevel AND q.isActive = true ORDER BY q.createdAt DESC";
        Query<Quiz> query = getCurrentSession().createQuery(hql, Quiz.class);
        query.setParameter("difficultyLevel", difficultyLevel);
        return query.getResultList();
    }
    
    @Override
    public List<Quiz> findActiveQuizzes() {
        String hql = "FROM Quiz q WHERE q.isActive = true ORDER BY q.createdAt DESC";
        Query<Quiz> query = getCurrentSession().createQuery(hql, Quiz.class);
        return query.getResultList();
    }
    
    @Override
    public List<Quiz> searchQuizzes(String searchTerm) {
        String hql = "FROM Quiz q WHERE q.isActive = true AND " +
                    "(LOWER(q.title) LIKE LOWER(:searchTerm) OR " +
                    "LOWER(q.description) LIKE LOWER(:searchTerm) OR " +
                    "LOWER(q.category) LIKE LOWER(:searchTerm)) " +
                    "ORDER BY q.createdAt DESC";
        Query<Quiz> query = getCurrentSession().createQuery(hql, Quiz.class);
        query.setParameter("searchTerm", "%" + searchTerm + "%");
        return query.getResultList();
    }
    
    @Override
    public List<String> getAllCategories() {
        String hql = "SELECT DISTINCT q.category FROM Quiz q WHERE q.isActive = true ORDER BY q.category";
        Query<String> query = getCurrentSession().createQuery(hql, String.class);
        return query.getResultList();
    }
    
    @Override
    public Quiz findWithQuestions(Long quizId) {
        String hql = "SELECT DISTINCT q FROM Quiz q " +
                "LEFT JOIN FETCH q.questions qq " +
                "LEFT JOIN FETCH qq.answerOptions " +
                "WHERE q.quizId = :quizId AND q.isActive = true";
        Query<Quiz> query = getCurrentSession().createQuery(hql, Quiz.class);
        query.setParameter("quizId", quizId);
        return query.uniqueResult();
    }
    
    @Override
    public List<Object[]> getQuizStatistics() {
        String hql = "SELECT q.category, COUNT(q), AVG(qa.score) " +
                    "FROM Quiz q LEFT JOIN q.attempts qa " +
                    "WHERE q.isActive = true " +
                    "GROUP BY q.category " +
                    "ORDER BY COUNT(q) DESC";
        Query<Object[]> query = getCurrentSession().createQuery(hql, Object[].class);
        return query.getResultList();
    }
}