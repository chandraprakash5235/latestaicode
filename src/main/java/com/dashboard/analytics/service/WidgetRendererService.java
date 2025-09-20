package com.dashboard.analytics.service;

import com.dashboard.analytics.model.WidgetConfig;
import com.dashboard.analytics.service.widget.WidgetRenderStrategy;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Service responsible for rendering widgets based on their configuration
 */
@Service
public class WidgetRendererService {
    
    private final Map<String, WidgetRenderStrategy> strategies;
    private final ObjectMapper objectMapper;
    
    @Autowired
    public WidgetRendererService(List<WidgetRenderStrategy> strategyList) {
        this.strategies = new HashMap<>();
        this.objectMapper = new ObjectMapper();
        
        // Register all available strategies
        for (WidgetRenderStrategy strategy : strategyList) {
            strategies.put(strategy.getWidgetType(), strategy);
        }
    }
    
    /**
     * Render a widget based on its configuration
     * 
     * @param widgetConfig the widget configuration
     * @return the rendered data as JsonNode
     * @throws IllegalArgumentException if the widget type is not supported
     */
    public JsonNode renderWidget(WidgetConfig widgetConfig) {
        if (widgetConfig == null) {
            throw new IllegalArgumentException("Widget configuration cannot be null");
        }
        
        String widgetType = widgetConfig.getType();
        if (widgetType == null || widgetType.trim().isEmpty()) {
            throw new IllegalArgumentException("Widget type cannot be null or empty");
        }
        
        WidgetRenderStrategy strategy = strategies.get(widgetType);
        if (strategy == null) {
            throw new IllegalArgumentException("Unsupported widget type: " + widgetType);
        }
        
        try {
            return strategy.render(widgetConfig);
        } catch (Exception e) {
            // Create error response
            ObjectNode errorNode = objectMapper.createObjectNode();
            errorNode.put("error", "Failed to render widget");
            errorNode.put("message", e.getMessage());
            return errorNode;
        }
    }
}