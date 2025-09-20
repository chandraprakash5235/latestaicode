package com.dashboard.analytics.service;

import com.dashboard.analytics.model.Dashboard;
import com.dashboard.analytics.repository.DashboardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service class for Dashboard operations
 */
@Service
public class DashboardService {
    
    private final DashboardRepository dashboardRepository;
    
    /**
     * Constructor with repository dependency
     * 
     * @param dashboardRepository the dashboard repository
     */
    @Autowired
    public DashboardService(DashboardRepository dashboardRepository) {
        this.dashboardRepository = dashboardRepository;
    }
    
    /**
     * Find all dashboards
     * 
     * @return list of all dashboards
     */
    public List<Dashboard> findAll() {
        return dashboardRepository.findAll();
    }
    
    /**
     * Find a dashboard by its ID
     * 
     * @param id the dashboard ID
     * @return the dashboard if found, otherwise empty
     */
    public Optional<Dashboard> findById(String id) {
        return dashboardRepository.findById(id);
    }
    
    /**
     * Save a dashboard
     * 
     * @param dashboard the dashboard to save
     * @return the saved dashboard
     */
    public Dashboard save(Dashboard dashboard) {
        return dashboardRepository.save(dashboard);
    }
    
    /**
     * Delete a dashboard by its ID
     * 
     * @param id the dashboard ID
     */
    public void deleteById(String id) {
        dashboardRepository.deleteById(id);
    }
    
    /**
     * Find a dashboard by its name
     * 
     * @param name the dashboard name
     * @return the dashboard if found
     */
    public Dashboard findByName(String name) {
        return dashboardRepository.findByName(name);
    }
}