package com.dashboard.analytics.service.widget;

import com.dashboard.analytics.model.Dimension;
import com.dashboard.analytics.model.Measure;
import com.dashboard.analytics.model.WidgetConfig;
import com.dashboard.analytics.service.SemanticService;
import com.dashboard.analytics.util.JsonConfigParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.*;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * Strategy for rendering Bar Chart widgets
 */
@Component
public class BarChartWidgetRenderStrategy implements WidgetRenderStrategy {

    private final JsonConfigParser jsonConfigParser;
    private final SemanticService semanticService;
    private final MongoTemplate mongoTemplate;
    private final ObjectMapper objectMapper;

    @Autowired
    public BarChartWidgetRenderStrategy(JsonConfigParser jsonConfigParser,
                                       SemanticService semanticService,
                                       MongoTemplate mongoTemplate) {
        this.jsonConfigParser = jsonConfigParser;
        this.semanticService = semanticService;
        this.mongoTemplate = mongoTemplate;
        this.objectMapper = new ObjectMapper();
    }

    @Override
    public JsonNode render(WidgetConfig widgetConfig) {
        try {
            // Parse the widget configuration
            JsonNode config = jsonConfigParser.parse(widgetConfig.getConfig());
            
            // Extract the measure ID and dimension ID from the configuration
            String measureId = jsonConfigParser.getStringValue(config, "measureId");
            String dimensionId = jsonConfigParser.getStringValue(config, "dimensionId");
            
            // Get the measure and dimension from the semantic service
            Measure measure = semanticService.getMeasureById(measureId);
            Dimension dimension = semanticService.getDimensionById(dimensionId);
            
            if (measure == null) {
                throw new IllegalArgumentException("Measure not found with ID: " + measureId);
            }
            
            if (dimension == null) {
                throw new IllegalArgumentException("Dimension not found with ID: " + dimensionId);
            }
            
            // Get the collection name and field names
            String collectionName = measure.getCollection();
            String measureField = measure.getField();
            String dimensionField = dimension.getField();
            String aggregationType = measure.getAggregationType();
            
            // Determine sort direction (optional from config, default to dimension)
            String sortBy = config.has("sortBy") ? jsonConfigParser.getStringValue(config, "sortBy") : "dimension";
            String sortDirection = config.has("sortDirection") ? 
                jsonConfigParser.getStringValue(config, "sortDirection") : "asc";
            
            // Build and execute the aggregation pipeline
            GroupOperation groupOperation = createGroupOperation(dimensionField, measureField, aggregationType);
            
            // Create sort operation
            SortOperation sortOperation;
            if ("value".equals(sortBy)) {
                sortOperation = Aggregation.sort(
                    "asc".equals(sortDirection) ? Sort.Direction.ASC : Sort.Direction.DESC, 
                    "value"
                );
            } else {
                // Default sort by dimension
                sortOperation = Aggregation.sort(
                    "asc".equals(sortDirection) ? Sort.Direction.ASC : Sort.Direction.DESC, 
                    "_id"
                );
            }
            
            // Create the aggregation pipeline
            Aggregation aggregation = Aggregation.newAggregation(
                groupOperation,
                sortOperation
            );
            
            // Execute the aggregation
            AggregationResults<Map> results = mongoTemplate.aggregate(
                aggregation, collectionName, Map.class);
            
            // Transform the results into the expected format
            List<Map> mappedResults = results.getMappedResults();
            ArrayNode dataArray = objectMapper.createArrayNode();
            
            for (Map result : mappedResults) {
                ObjectNode dataPoint = objectMapper.createObjectNode();
                dataPoint.put("category", String.valueOf(result.get("_id")));
                dataPoint.put("value", Double.parseDouble(String.valueOf(result.get("value"))));
                dataArray.add(dataPoint);
            }
            
            return dataArray;
            
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to parse widget configuration", e);
        }
    }
    
    private GroupOperation createGroupOperation(String dimensionField, String measureField, String aggregationType) {
        GroupOperation groupOperation;
        
        switch (aggregationType.toLowerCase()) {
            case "sum":
                groupOperation = Aggregation.group("$" + dimensionField)
                    .sum("$" + measureField).as("value");
                break;
            case "avg":
                groupOperation = Aggregation.group("$" + dimensionField)
                    .avg("$" + measureField).as("value");
                break;
            case "min":
                groupOperation = Aggregation.group("$" + dimensionField)
                    .min("$" + measureField).as("value");
                break;
            case "max":
                groupOperation = Aggregation.group("$" + dimensionField)
                    .max("$" + measureField).as("value");
                break;
            case "count":
                groupOperation = Aggregation.group("$" + dimensionField)
                    .count().as("value");
                break;
            default:
                throw new IllegalArgumentException("Unsupported aggregation type: " + aggregationType);
        }
        
        return groupOperation;
    }

    @Override
    public String getWidgetType() {
        return "bar_chart";
    }
}