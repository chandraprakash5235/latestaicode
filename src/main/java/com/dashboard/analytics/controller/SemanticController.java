package com.dashboard.analytics.controller;

import com.dashboard.analytics.model.Dimension;
import com.dashboard.analytics.model.Measure;
import com.dashboard.analytics.service.SemanticService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST Controller for the Semantic Layer API.
 * Provides endpoints to access dimensions and measures.
 */
@RestController
@RequestMapping("/api")
public class SemanticController {

    private final SemanticService semanticService;

    /**
     * Constructor with dependency injection
     * 
     * @param semanticService The semantic service
     */
    @Autowired
    public SemanticController(SemanticService semanticService) {
        this.semanticService = semanticService;
    }

    /**
     * Get all dimensions
     * 
     * @return List of all dimensions
     */
    @GetMapping("/dimensions")
    public ResponseEntity<List<Dimension>> getAllDimensions() {
        List<Dimension> dimensions = semanticService.getAllDimensions();
        return new ResponseEntity<>(dimensions, HttpStatus.OK);
    }

    /**
     * Get a specific dimension by ID
     * 
     * @param id The dimension ID
     * @return The dimension if found, or 404 if not found
     */
    @GetMapping("/dimensions/{id}")
    public ResponseEntity<Dimension> getDimensionById(@PathVariable String id) {
        Dimension dimension = semanticService.getDimensionById(id);
        if (dimension != null) {
            return new ResponseEntity<>(dimension, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    /**
     * Get all measures
     * 
     * @return List of all measures
     */
    @GetMapping("/measures")
    public ResponseEntity<List<Measure>> getAllMeasures() {
        List<Measure> measures = semanticService.getAllMeasures();
        return new ResponseEntity<>(measures, HttpStatus.OK);
    }

    /**
     * Get a specific measure by ID
     * 
     * @param id The measure ID
     * @return The measure if found, or 404 if not found
     */
    @GetMapping("/measures/{id}")
    public ResponseEntity<Measure> getMeasureById(@PathVariable String id) {
        Measure measure = semanticService.getMeasureById(id);
        if (measure != null) {
            return new ResponseEntity<>(measure, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}