package com.dashboard.analytics.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

/**
 * Utility class for parsing JSON configuration from widget configs
 */
@Component
public class JsonConfigParser {
    
    private final ObjectMapper objectMapper;
    
    public JsonConfigParser() {
        this.objectMapper = new ObjectMapper();
    }
    
    /**
     * Parse a JSON string into a JsonNode
     * 
     * @param jsonConfig the JSON configuration string
     * @return the parsed JsonNode
     * @throws JsonProcessingException if parsing fails
     */
    public JsonNode parse(String jsonConfig) throws JsonProcessingException {
        if (jsonConfig == null || jsonConfig.trim().isEmpty()) {
            throw new IllegalArgumentException("JSON configuration cannot be null or empty");
        }
        return objectMapper.readTree(jsonConfig);
    }
    
    /**
     * Extract a string value from a JsonNode by path
     * 
     * @param jsonNode the JsonNode to extract from
     * @param path the path to the value
     * @return the string value
     * @throws IllegalArgumentException if the path doesn't exist
     */
    public String getStringValue(JsonNode jsonNode, String path) {
        if (jsonNode == null) {
            throw new IllegalArgumentException("JsonNode cannot be null");
        }
        
        JsonNode node = jsonNode.path(path);
        if (node.isMissingNode() || node.isNull()) {
            throw new IllegalArgumentException("Path '" + path + "' not found in JSON configuration");
        }
        
        return node.asText();
    }
    
    /**
     * Extract a numeric value from a JsonNode by path
     * 
     * @param jsonNode the JsonNode to extract from
     * @param path the path to the value
     * @return the numeric value as double
     * @throws IllegalArgumentException if the path doesn't exist or value is not numeric
     */
    public double getNumericValue(JsonNode jsonNode, String path) {
        if (jsonNode == null) {
            throw new IllegalArgumentException("JsonNode cannot be null");
        }
        
        JsonNode node = jsonNode.path(path);
        if (node.isMissingNode() || node.isNull()) {
            throw new IllegalArgumentException("Path '" + path + "' not found in JSON configuration");
        }
        
        if (!node.isNumber()) {
            throw new IllegalArgumentException("Value at path '" + path + "' is not a number");
        }
        
        return node.asDouble();
    }
    
    /**
     * Create a simple JSON object with a single value
     * 
     * @param key the key
     * @param value the value
     * @return the JsonNode representing the object
     */
    public JsonNode createSimpleJsonObject(String key, Object value) {
        return objectMapper.createObjectNode().put(key, String.valueOf(value));
    }
    
    /**
     * Get the ObjectMapper instance
     * 
     * @return the ObjectMapper
     */
    public ObjectMapper getObjectMapper() {
        return objectMapper;
    }
}