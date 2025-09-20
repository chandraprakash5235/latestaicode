package com.dashboard.analytics.model;

import java.util.Objects;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;

/**
 * Represents a dimension in the semantic layer.
 * Dimensions are attributes that can be used to categorize, segment, or group data.
 */
@Document(collection = "dimensions")
public class Dimension {
    
    @Id
    private String id;
    
    @Indexed(unique = true)
    private String name;
    private String description;
    private String dataType;
    private String category;
    
    /**
     * Default constructor
     */
    public Dimension() {
    }
    
    /**
     * Parameterized constructor
     * 
     * @param id Unique identifier for the dimension
     * @param name Display name of the dimension
     * @param description Description of the dimension
     * @param dataType Data type of the dimension (e.g., STRING, NUMBER, DATE)
     * @param category Category the dimension belongs to
     */
    public Dimension(String id, String name, String description, String dataType, String category) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.dataType = dataType;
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
     * @return the dataType
     */
    public String getDataType() {
        return dataType;
    }
    
    /**
     * @param dataType the dataType to set
     */
    public void setDataType(String dataType) {
        this.dataType = dataType;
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
        Dimension dimension = (Dimension) o;
        return Objects.equals(id, dimension.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return "Dimension{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", dataType='" + dataType + '\'' +
                ", category='" + category + '\'' +
                '}';
    }
}