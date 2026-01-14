package com.mentra.dao;

import java.util.List;

public interface BaseDAO<T, ID> {
    
    /**
     * Save or update an entity
     * @param entity the entity to save
     * @return the saved entity
     */
    T save(T entity);
    
    /**
     * Find an entity by its ID
     * @param id the entity ID
     * @return the entity or null if not found
     */
    T findById(ID id);
    
    /**
     * Find all entities
     * @return list of all entities
     */
    List<T> findAll();
    
    /**
     * Update an existing entity
     * @param entity the entity to update
     * @return the updated entity
     */
    T update(T entity);
    
    /**
     * Delete an entity by ID
     * @param id the entity ID
     */
    void deleteById(ID id);
    
    /**
     * Delete an entity
     * @param entity the entity to delete
     */
    void delete(T entity);
    
    /**
     * Check if an entity exists by ID
     * @param id the entity ID
     * @return true if exists, false otherwise
     */
    boolean existsById(ID id);
    
    /**
     * Count total number of entities
     * @return total count
     */
    long count();
}