package com.mentra.dao;

import com.mentra.model.LearningResource;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class LearningResourceDAOImpl extends BaseDAOImpl<LearningResource, Long> implements LearningResourceDAO {
    
    @Override
    public List<LearningResource> findByCategory(String category) {
        String hql = "FROM LearningResource lr WHERE lr.category = :category AND lr.isActive = true ORDER BY lr.createdAt DESC";
        Query<LearningResource> query = getCurrentSession().createQuery(hql, LearningResource.class);
        query.setParameter("category", category);
        return query.getResultList();
    }
    
    @Override
    public List<LearningResource> findFeaturedResources() {
        String hql = "FROM LearningResource lr WHERE lr.isFeatured = true AND lr.isActive = true ORDER BY lr.viewCount DESC, lr.createdAt DESC";
        Query<LearningResource> query = getCurrentSession().createQuery(hql, LearningResource.class);
        return query.getResultList();
    }
    
    @Override
    public List<LearningResource> findByResourceType(LearningResource.ResourceType resourceType) {
        String hql = "FROM LearningResource lr WHERE lr.resourceType = :resourceType AND lr.isActive = true ORDER BY lr.createdAt DESC";
        Query<LearningResource> query = getCurrentSession().createQuery(hql, LearningResource.class);
        query.setParameter("resourceType", resourceType);
        return query.getResultList();
    }
    
    @Override
    public List<LearningResource> findByDifficultyLevel(LearningResource.DifficultyLevel difficultyLevel) {
        String hql = "FROM LearningResource lr WHERE lr.difficultyLevel = :difficultyLevel AND lr.isActive = true ORDER BY lr.createdAt DESC";
        Query<LearningResource> query = getCurrentSession().createQuery(hql, LearningResource.class);
        query.setParameter("difficultyLevel", difficultyLevel);
        return query.getResultList();
    }
    
    @Override
    public List<LearningResource> searchResources(String searchTerm) {
        String hql = "FROM LearningResource lr WHERE lr.isActive = true AND " +
                    "(LOWER(lr.title) LIKE LOWER(:searchTerm) OR " +
                    "LOWER(lr.content) LIKE LOWER(:searchTerm) OR " +
                    "LOWER(lr.tags) LIKE LOWER(:searchTerm)) " +
                    "ORDER BY lr.viewCount DESC, lr.createdAt DESC";
        Query<LearningResource> query = getCurrentSession().createQuery(hql, LearningResource.class);
        query.setParameter("searchTerm", "%" + searchTerm + "%");
        return query.getResultList();
    }
    
    @Override
    public List<LearningResource> findMostViewedResources(int limit) {
        String hql = "FROM LearningResource lr WHERE lr.isActive = true ORDER BY lr.viewCount DESC, lr.createdAt DESC";
        Query<LearningResource> query = getCurrentSession().createQuery(hql, LearningResource.class);
        query.setMaxResults(limit);
        return query.getResultList();
    }
    
    @Override
    public List<LearningResource> findRecentResources(int limit) {
        String hql = "FROM LearningResource lr WHERE lr.isActive = true ORDER BY lr.createdAt DESC";
        Query<LearningResource> query = getCurrentSession().createQuery(hql, LearningResource.class);
        query.setMaxResults(limit);
        return query.getResultList();
    }
    
    @Override
    public List<String> getAllCategories() {
        String hql = "SELECT DISTINCT lr.category FROM LearningResource lr WHERE lr.isActive = true ORDER BY lr.category";
        Query<String> query = getCurrentSession().createQuery(hql, String.class);
        return query.getResultList();
    }
    
    @Override
    public void incrementViewCount(Long resourceId) {
        String hql = "UPDATE LearningResource lr SET lr.viewCount = lr.viewCount + 1 WHERE lr.resourceId = :resourceId";
        Query<?> query = getCurrentSession().createQuery(hql);
        query.setParameter("resourceId", resourceId);
        query.executeUpdate();
    }
}