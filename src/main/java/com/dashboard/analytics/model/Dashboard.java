package com.dashboard.analytics.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Dashboard represents a container that holds a list of configured widgets.
 * This is the main document stored in MongoDB.
 */
@Document(collection = "dashboards")
public class Dashboard {
    
    @Id
    private String id;
    
    @Indexed(unique = true)
    private String name;
    
    private String description;
    private List<WidgetConfig> widgets;
    private String createdBy;
    private String createdAt;
    
    /**
     * Default constructor
     */
    public Dashboard() {
        this.widgets = new ArrayList<>();
    }
    
    /**
     * Constructor with all fields
     * 
     * @param id the dashboard identifier
     * @param name the dashboard name
     * @param description the dashboard description
     * @param widgets the list of widget configurations
     * @param createdBy the user who created the dashboard
     * @param createdAt the creation timestamp
     */
    public Dashboard(String id, String name, String description, List<WidgetConfig> widgets, 
                    String createdBy, String createdAt) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.widgets = widgets != null ? widgets : new ArrayList<>();
        this.createdBy = createdBy;
        this.createdAt = createdAt;
    }
    
    /**
     * Get the dashboard identifier
     * 
     * @return the dashboard identifier
     */
    public String getId() {
        return id;
    }
    
    /**
     * Set the dashboard identifier
     * 
     * @param id the dashboard identifier to set
     */
    public void setId(String id) {
        this.id = id;
    }
    
    /**
     * Get the dashboard name
     * 
     * @return the dashboard name
     */
    public String getName() {
        return name;
    }
    
    /**
     * Set the dashboard name
     * 
     * @param name the dashboard name to set
     */
    public void setName(String name) {
        this.name = name;
    }
    
    /**
     * Get the dashboard description
     * 
     * @return the dashboard description
     */
    public String getDescription() {
        return description;
    }
    
    /**
     * Set the dashboard description
     * 
     * @param description the dashboard description to set
     */
    public void setDescription(String description) {
        this.description = description;
    }
    
    /**
     * Get the list of widget configurations
     * 
     * @return the list of widget configurations
     */
    public List<WidgetConfig> getWidgets() {
        return widgets;
    }
    
    /**
     * Set the list of widget configurations
     * 
     * @param widgets the list of widget configurations to set
     */
    public void setWidgets(List<WidgetConfig> widgets) {
        this.widgets = widgets != null ? widgets : new ArrayList<>();
    }
    
    /**
     * Get the user who created the dashboard
     * 
     * @return the creator's identifier
     */
    public String getCreatedBy() {
        return createdBy;
    }
    
    /**
     * Set the user who created the dashboard
     * 
     * @param createdBy the creator's identifier to set
     */
    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }
    
    /**
     * Get the creation timestamp
     * 
     * @return the creation timestamp
     */
    public String getCreatedAt() {
        return createdAt;
    }
    
    /**
     * Set the creation timestamp
     * 
     * @param createdAt the creation timestamp to set
     */
    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }
    
    /**
     * Add a widget configuration to this dashboard
     * 
     * @param widget the widget configuration to add
     * @return true if the widget was added successfully
     */
    public boolean addWidget(WidgetConfig widget) {
        if (widget == null) {
            return false;
        }
        return this.widgets.add(widget);
    }
    
    /**
     * Remove a widget configuration from this dashboard by its ID
     * 
     * @param widgetId the ID of the widget to remove
     * @return true if the widget was removed successfully
     */
    public boolean removeWidgetById(String widgetId) {
        return this.widgets.removeIf(widget -> widget.getId().equals(widgetId));
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Dashboard dashboard = (Dashboard) o;
        return Objects.equals(id, dashboard.id) &&
               Objects.equals(name, dashboard.name) &&
               Objects.equals(description, dashboard.description) &&
               Objects.equals(widgets, dashboard.widgets) &&
               Objects.equals(createdBy, dashboard.createdBy) &&
               Objects.equals(createdAt, dashboard.createdAt);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id, name, description, widgets, createdBy, createdAt);
    }
    
    @Override
    public String toString() {
        return "Dashboard{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", widgets=" + widgets +
                ", createdBy='" + createdBy + '\'' +
                ", createdAt='" + createdAt + '\'' +
                '}';
    }
}