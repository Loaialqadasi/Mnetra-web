package com.mentra.dao;

import com.mentra.model.LearningResource;
import java.util.List;

public interface LearningResourceDAO extends BaseDAO<LearningResource, Long> {
    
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
    List<LearningResource> findFeaturedResources();
    
    /**
     * Find resources by type
     * @param resourceType the resource type
     * @return list of resources of the specified type
     */
    List<LearningResource> findByResourceType(LearningResource.ResourceType resourceType);
    
    /**
     * Find resources by difficulty level
     * @param difficultyLevel the difficulty level
     * @return list of resources with the specified difficulty
     */
    List<LearningResource> findByDifficultyLevel(LearningResource.DifficultyLevel difficultyLevel);
    
    /**
     * Search resources by title or content
     * @param searchTerm the search term
     * @return list of matching resources
     */
    List<LearningResource> searchResources(String searchTerm);
    
    /**
     * Find most viewed resources
     * @param limit the maximum number of resources to return
     * @return list of most viewed resources
     */
    List<LearningResource> findMostViewedResources(int limit);
    
    /**
     * Find recent resources
     * @param limit the maximum number of resources to return
     * @return list of recent resources
     */
    List<LearningResource> findRecentResources(int limit);
    
    /**
     * Get all categories
     * @return list of distinct categories
     */
    List<String> getAllCategories();
    
    /**
     * Increment view count for a resource
     * @param resourceId the resource ID
     */
    void incrementViewCount(Long resourceId);
}