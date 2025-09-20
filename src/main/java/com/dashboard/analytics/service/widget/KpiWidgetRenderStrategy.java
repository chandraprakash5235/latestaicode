package com.dashboard.analytics.service.widget;

import com.dashboard.analytics.model.Measure;
import com.dashboard.analytics.model.WidgetConfig;
import com.dashboard.analytics.service.SemanticService;
import com.dashboard.analytics.util.JsonConfigParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.AggregationOperation;
import org.springframework.data.mongodb.core.aggregation.AggregationResults;
import org.springframework.data.mongodb.core.aggregation.GroupOperation;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * Strategy for rendering KPI widgets
 */
@Component
public class KpiWidgetRenderStrategy implements WidgetRenderStrategy {

    private final JsonConfigParser jsonConfigParser;
    private final SemanticService semanticService;
    private final MongoTemplate mongoTemplate;

    @Autowired
    public KpiWidgetRenderStrategy(JsonConfigParser jsonConfigParser, 
                                  SemanticService semanticService,
                                  MongoTemplate mongoTemplate) {
        this.jsonConfigParser = jsonConfigParser;
        this.semanticService = semanticService;
        this.mongoTemplate = mongoTemplate;
    }

    @Override
    public JsonNode render(WidgetConfig widgetConfig) {
        try {
            // Parse the widget configuration
            JsonNode config = jsonConfigParser.parse(widgetConfig.getConfig());
            
            // Extract the measure ID from the configuration
            String measureId = jsonConfigParser.getStringValue(config, "measureId");
            
            // Get the measure from the semantic service
            Measure measure = semanticService.getMeasureById(measureId);
            if (measure == null) {
                throw new IllegalArgumentException("Measure not found with ID: " + measureId);
            }
            
            // Get the collection name and field name from the measure
            String collectionName = measure.getCollection();
            String fieldName = measure.getField();
            String aggregationType = measure.getAggregationType();
            
            // Build and execute the aggregation pipeline
            AggregationOperation groupOperation = createGroupOperation(fieldName, aggregationType);
            Aggregation aggregation = Aggregation.newAggregation(groupOperation);
            
            AggregationResults<Map> results = mongoTemplate.aggregate(
                aggregation, collectionName, Map.class);
            
            if (results.getMappedResults().isEmpty()) {
                // Return default value if no results
                return jsonConfigParser.createSimpleJsonObject("value", 0);
            }
            
            // Extract the result value
            Map<String, Object> result = results.getMappedResults().get(0);
            Object value = result.get("value");
            
            // Create the response JSON
            return jsonConfigParser.createSimpleJsonObject("value", value);
            
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to parse widget configuration", e);
        }
    }
    
    private AggregationOperation createGroupOperation(String fieldName, String aggregationType) {
        GroupOperation groupOperation;
        
        switch (aggregationType.toLowerCase()) {
            case "sum":
                groupOperation = Aggregation.group().sum("$" + fieldName).as("value");
                break;
            case "avg":
                groupOperation = Aggregation.group().avg("$" + fieldName).as("value");
                break;
            case "min":
                groupOperation = Aggregation.group().min("$" + fieldName).as("value");
                break;
            case "max":
                groupOperation = Aggregation.group().max("$" + fieldName).as("value");
                break;
            case "count":
                groupOperation = Aggregation.group().count().as("value");
                break;
            default:
                throw new IllegalArgumentException("Unsupported aggregation type: " + aggregationType);
        }
        
        return groupOperation;
    }

    @Override
    public String getWidgetType() {
        return "kpi";
    }
}