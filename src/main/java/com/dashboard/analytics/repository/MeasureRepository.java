package com.dashboard.analytics.repository;

import com.dashboard.analytics.model.Measure;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Measure documents
 */
@Repository
public interface MeasureRepository extends MongoRepository<Measure, String> {
    
    /**
     * Find a measure by its name
     * 
     * @param name The measure name
     * @return The measure if found
     */
    Measure findByName(String name);
}