package com.dashboard.analytics.repository;

import com.dashboard.analytics.model.Dimension;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Dimension documents
 */
@Repository
public interface DimensionRepository extends MongoRepository<Dimension, String> {
    
    /**
     * Find a dimension by its name
     * 
     * @param name The dimension name
     * @return The dimension if found
     */
    Dimension findByName(String name);
}