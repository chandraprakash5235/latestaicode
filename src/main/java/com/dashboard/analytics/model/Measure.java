package com.dashboard.analytics.model;

import java.util.Objects;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;

/**
 * Represents a measure in the semantic layer.
 * Measures are quantitative values that can be aggregated and analyzed.
 */
@Document(collection = "measures")
public class Measure {
    
    @Id
    private String id;
    
    @Indexed(unique = true)
    private String name;
    private String description;
    private String aggregationType;
    private String formula;
    private String category;
    
    /**
     * Default constructor
     */
    public Measure() {
    }
    
    /**
     * Parameterized constructor
     * 
     * @param id Unique identifier for the measure
     * @param name Display name of the measure
     * @param description Description of the measure
     * @param aggregationType Type of aggregation (e.g., SUM, AVG, COUNT)
     * @param formula Formula or expression used to calculate the measure
     * @param category Category the measure belongs to
     */
    public Measure(String id, String name, String description, String aggregationType, String formula, String category) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.aggregationType = aggregationType;
        this.formula = formula;
        this.category = category;
    }
    
    /**
     * @return the id
     */
    public String getId() {
        return id;
    }
    
    /**
     * @param id the id to set
     */
    public void setId(String id) {
        this.id = id;
    }
    
    /**
     * @return the name
     */
    public String getName() {
        return name;
    }
    
    /**
     * @param name the name to set
     */
    public void setName(String name) {
        this.name = name;
    }
    
    /**
     * @return the description
     */
    public String getDescription() {
        return description;
    }
    
    /**
     * @param description the description to set
     */
    public void setDescription(String description) {
        this.description = description;
    }
    
    /**
     * @return the aggregationType
     */
    public String getAggregationType() {
        return aggregationType;
    }
    
    /**
     * @param aggregationType the aggregationType to set
     */
    public void setAggregationType(String aggregationType) {
        this.aggregationType = aggregationType;
    }
    
    /**
     * @return the formula
     */
    public String getFormula() {
        return formula;
    }
    
    /**
     * @param formula the formula to set
     */
    public void setFormula(String formula) {
        this.formula = formula;
    }
    
    /**
     * @return the category
     */
    public String getCategory() {
        return category;
    }
    
    /**
     * @param category the category to set
     */
    public void setCategory(String category) {
        this.category = category;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Measure measure = (Measure) o;
        return Objects.equals(id, measure.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return "Measure{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", aggregationType='" + aggregationType + '\'' +
                ", formula='" + formula + '\'' +
                ", category='" + category + '\'' +
                '}';
    }
}