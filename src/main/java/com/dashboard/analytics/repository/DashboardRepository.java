package com.dashboard.analytics.repository;

import com.dashboard.analytics.model.Dashboard;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Dashboard entities
 */
@Repository
public interface DashboardRepository extends MongoRepository<Dashboard, String> {
    
    /**
     * Find a dashboard by its name
     * 
     * @param name the dashboard name
     * @return the dashboard with the given name, if found
     */
    Dashboard findByName(String name);
}