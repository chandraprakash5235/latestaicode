package com.dashboard.analytics.model;

import java.util.Objects;

/**
 * WidgetConfig represents the configuration for a widget that can be embedded in a Dashboard.
 * This class is not a separate MongoDB document but is embedded within Dashboard documents.
 */
public class WidgetConfig {
    
    private String id;
    private String type;
    private String title;
    private String config;
    
    /**
     * Default constructor
     */
    public WidgetConfig() {
    }
    
    /**
     * Constructor with all fields
     * 
     * @param id the widget identifier within the dashboard
     * @param type the widget type (e.g., "kpi", "bar_chart")
     * @param title the widget title
     * @param config the raw JSON configuration for this widget
     */
    public WidgetConfig(String id, String type, String title, String config) {
        this.id = id;
        this.type = type;
        this.title = title;
        this.config = config;
    }
    
    /**
     * Get the widget identifier
     * 
     * @return the widget identifier
     */
    public String getId() {
        return id;
    }
    
    /**
     * Set the widget identifier
     * 
     * @param id the widget identifier to set
     */
    public void setId(String id) {
        this.id = id;
    }
    
    /**
     * Get the widget type
     * 
     * @return the widget type
     */
    public String getType() {
        return type;
    }
    
    /**
     * Set the widget type
     * 
     * @param type the widget type to set
     */
    public void setType(String type) {
        this.type = type;
    }
    
    /**
     * Get the widget title
     * 
     * @return the widget title
     */
    public String getTitle() {
        return title;
    }
    
    /**
     * Set the widget title
     * 
     * @param title the widget title to set
     */
    public void setTitle(String title) {
        this.title = title;
    }
    
    /**
     * Get the widget configuration
     * 
     * @return the widget configuration as JSON string
     */
    public String getConfig() {
        return config;
    }
    
    /**
     * Set the widget configuration
     * 
     * @param config the widget configuration as JSON string
     */
    public void setConfig(String config) {
        this.config = config;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        WidgetConfig that = (WidgetConfig) o;
        return Objects.equals(id, that.id) &&
               Objects.equals(type, that.type) &&
               Objects.equals(title, that.title) &&
               Objects.equals(config, that.config);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id, type, title, config);
    }
    
    @Override
    public String toString() {
        return "WidgetConfig{" +
                "id='" + id + '\'' +
                ", type='" + type + '\'' +
                ", title='" + title + '\'' +
                ", config='" + config + '\'' +
                '}';
    }
}