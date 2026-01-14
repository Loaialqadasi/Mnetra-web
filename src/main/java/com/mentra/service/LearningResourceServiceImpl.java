package com.mentra.service;

import com.mentra.dao.LearningResourceDAO;
import com.mentra.model.LearningResource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class LearningResourceServiceImpl implements LearningResourceService {
    
    @Autowired
    private LearningResourceDAO learningResourceDAO;
    
    @Override
    public LearningResource createResource(LearningResource resource) {
        return learningResourceDAO.save(resource);
    }
    
    @Override
    public LearningResource findById(Long resourceId) {
        return learningResourceDAO.findById(resourceId);
    }
    
    @Override
    public List<LearningResource> getAllResources() {
        return learningResourceDAO.findAll();
    }
    
    @Override
    public List<LearningResource> findByCategory(String category) {
        return learningResourceDAO.findByCategory(category);
    }
    
    @Override
    public List<LearningResource> getFeaturedResources() {
        return learningResourceDAO.findFeaturedResources();
    }
    
    @Override
    public List<LearningResource> searchResources(String searchTerm) {
        return learningResourceDAO.searchResources(searchTerm);
    }
    
    @Override
    public List<LearningResource> getMostViewedResources(int limit) {
        return learningResourceDAO.findMostViewedResources(limit);
    }
    
    @Override
    public List<LearningResource> getRecentResources(int limit) {
        return learningResourceDAO.findRecentResources(limit);
    }
    
    @Override
    public List<String> getAllCategories() {
        return learningResourceDAO.getAllCategories();
    }
    
    @Override
    public LearningResource viewResource(Long resourceId) {
        LearningResource resource = learningResourceDAO.findById(resourceId);
        if (resource != null) {
            learningResourceDAO.incrementViewCount(resourceId);
            resource.incrementViewCount();
        }
        return resource;
    }
    
    @Override
    public LearningResource updateResource(LearningResource resource) {
        return learningResourceDAO.update(resource);
    }
    
    @Override
    public void deleteResource(Long resourceId) {
        LearningResource resource = learningResourceDAO.findById(resourceId);
        if (resource != null) {
            resource.setIsActive(false);
            learningResourceDAO.update(resource);
        }
    }
}