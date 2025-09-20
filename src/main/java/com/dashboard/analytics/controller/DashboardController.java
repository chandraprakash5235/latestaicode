package com.dashboard.analytics.controller;

import com.dashboard.analytics.model.Dashboard;
import com.dashboard.analytics.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * REST Controller for Dashboard operations
 */
@RestController
@RequestMapping("/api/dashboards")
public class DashboardController {
    
    private final DashboardService dashboardService;
    
    /**
     * Constructor with service dependency
     * 
     * @param dashboardService the dashboard service
     */
    @Autowired
    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }
    
    /**
     * Get all dashboards
     * 
     * @return list of all dashboards
     */
    @GetMapping
    public ResponseEntity<List<Dashboard>> getAllDashboards() {
        List<Dashboard> dashboards = dashboardService.findAll();
        return ResponseEntity.ok(dashboards);
    }
    
    /**
     * Get a dashboard by its ID
     * 
     * @param id the dashboard ID
     * @return the dashboard if found, otherwise 404
     */
    @GetMapping("/{id}")
    public ResponseEntity<Dashboard> getDashboardById(@PathVariable String id) {
        Optional<Dashboard> dashboard = dashboardService.findById(id);
        return dashboard.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
    
    /**
     * Create a new dashboard
     * 
     * @param dashboard the dashboard to create
     * @return the created dashboard with 201 status
     */
    @PostMapping
    public ResponseEntity<Dashboard> createDashboard(@RequestBody Dashboard dashboard) {
        Dashboard savedDashboard = dashboardService.save(dashboard);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedDashboard);
    }
    
    /**
     * Delete a dashboard by its ID
     * 
     * @param id the dashboard ID
     * @return 204 if deleted, 404 if not found
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDashboard(@PathVariable String id) {
        Optional<Dashboard> dashboard = dashboardService.findById(id);
        if (dashboard.isPresent()) {
            dashboardService.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}