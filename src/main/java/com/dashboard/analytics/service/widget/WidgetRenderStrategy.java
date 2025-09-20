package com.dashboard.analytics.service.widget;

import com.dashboard.analytics.model.WidgetConfig;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Interface for widget rendering strategies
 */
public interface WidgetRenderStrategy {
    
    /**
     * Render a widget based on its configuration
     * 
     * @param widgetConfig the widget configuration
     * @return the rendered data as JsonNode
     */
    JsonNode render(WidgetConfig widgetConfig);
    
    /**
     * Get the widget type this strategy handles
     * 
     * @return the widget type string
     */
    String getWidgetType();
}