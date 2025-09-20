package com.dashboard.analytics.controller;

import com.dashboard.analytics.model.WidgetConfig;
import com.dashboard.analytics.service.WidgetRendererService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller for widget rendering operations
 */
@RestController
@RequestMapping("/api/render")
public class WidgetController {
    
    private final WidgetRendererService widgetRendererService;
    private final ObjectMapper objectMapper;
    
    @Autowired
    public WidgetController(WidgetRendererService widgetRendererService) {
        this.widgetRendererService = widgetRendererService;
        this.objectMapper = new ObjectMapper();
    }
    
    /**
     * Render a widget based on its configuration
     * 
     * @param widgetConfig the widget configuration
     * @return the rendered data as JSON
     */
    @PostMapping("/widget")
    public ResponseEntity<JsonNode> renderWidget(@RequestBody WidgetConfig widgetConfig) {
        try {
            JsonNode result = widgetRendererService.renderWidget(widgetConfig);
            
            // Check if the result contains an error
            if (result.has("error")) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result);
            }
            
            return ResponseEntity.ok(result);
        } catch (IllegalArgumentException e) {
            // Handle validation errors
            ObjectNode errorNode = objectMapper.createObjectNode();
            errorNode.put("error", "Invalid widget configuration");
            errorNode.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorNode);
        } catch (Exception e) {
            // Handle unexpected errors
            ObjectNode errorNode = objectMapper.createObjectNode();
            errorNode.put("error", "Failed to render widget");
            errorNode.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorNode);
        }
    }
}