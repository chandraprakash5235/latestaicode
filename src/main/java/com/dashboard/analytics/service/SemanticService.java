package com.dashboard.analytics.service;

import com.dashboard.analytics.model.Dimension;
import com.dashboard.analytics.model.Measure;
import com.dashboard.analytics.repository.DimensionRepository;
import com.dashboard.analytics.repository.MeasureRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service class for the Semantic Layer API.
 * Provides methods to retrieve dimensions and measures from MongoDB.
 */
@Service
public class SemanticService {

    private final DimensionRepository dimensionRepository;
    private final MeasureRepository measureRepository;

    /**
     * Constructor with dependency injection
     * 
     * @param dimensionRepository Repository for dimensions
     * @param measureRepository Repository for measures
     */
    @Autowired
    public SemanticService(DimensionRepository dimensionRepository, MeasureRepository measureRepository) {
        this.dimensionRepository = dimensionRepository;
        this.measureRepository = measureRepository;
    }

    /**
     * Returns a list of all available dimensions from the database.
     *
     * @return List of dimensions
     */
    public List<Dimension> getAllDimensions() {
        return dimensionRepository.findAll();
    }
    
    /**
     * Returns a list of all available measures from the database.
     *
     * @return List of measures
     */
    public List<Measure> getAllMeasures() {
        return measureRepository.findAll();
    }
    
    /**
     * Returns a dimension by its ID.
     *
     * @param id The dimension ID
     * @return The dimension if found, null otherwise
     */
    public Dimension getDimensionById(String id) {
        Optional<Dimension> dimension = dimensionRepository.findById(id);
        return dimension.orElse(null);
    }
    
    /**
     * Returns a measure by its ID.
     *
     * @param id The measure ID
     * @return The measure if found, null otherwise
     */
    public Measure getMeasureById(String id) {
        Optional<Measure> measure = measureRepository.findById(id);
        return measure.orElse(null);
    }
}