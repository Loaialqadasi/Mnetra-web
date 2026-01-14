package com.mentra.service;

import com.mentra.model.LearningResource;
import java.util.List;

public interface LearningResourceService {
    
    /**
     * Create a new learning resource
     * @param resource the resource to create
     * @return the created resource
     */
    LearningResource createResource(LearningResource resource);
    
    /**
     * Find resource by ID
     * @param resourceId the resource ID
     * @return resource if found, null otherwise
     */
    LearningResource findById(Long resourceId);
    
    /**
     * Get all active resources
     * @return list of active resources
     */
    List<LearningResource> getAllResources();
    
    /**
     * Find resources by category
     * @param category the resource category
     * @return list of resources in the category
     */
    List<LearningResource> findByCategory(String category);
    
    /**
     * Find featured resources
     * @return list of featured resources
     */
    List<LearningResource> getFeaturedResources();
    
    /**
     * Search resources
     * @param searchTerm the search term
     * @return list of matching resources
     */
    List<LearningResource> searchResources(String searchTerm);
    
    /**
     * Get most viewed resources
     * @param limit the maximum number of resources to return
     * @return list of most viewed resources
     */
    List<LearningResource> getMostViewedResources(int limit);
    
    /**
     * Get recent resources
     * @param limit the maximum number of resources to return
     * @return list of recent resources
     */
    List<LearningResource> getRecentResources(int limit);
    
    /**
     * Get all categories
     * @return list of distinct categories
     */
    List<String> getAllCategories();
    
    /**
     * View a resource (increments view count)
     * @param resourceId the resource ID
     * @return the resource
     */
    LearningResource viewResource(Long resourceId);
    
    /**
     * Update a resource
     * @param resource the resource to update
     * @return the updated resource
     */
    LearningResource updateResource(LearningResource resource);
    
    /**
     * Delete a resource
     * @param resourceId the resource ID
     */
    void deleteResource(Long resourceId);
}