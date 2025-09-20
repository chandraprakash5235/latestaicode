package com.dashboard.analytics.service.widget;

import com.dashboard.analytics.model.Measure;
import com.dashboard.analytics.model.WidgetConfig;
import com.dashboard.analytics.service.N8nAIService;
import com.dashboard.analytics.service.SemanticService;
import com.dashboard.analytics.util.JsonConfigParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.*;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * Strategy for rendering Anomaly Chart widgets with AI integration
 */
@Component
public class AnomalyChartWidgetRenderStrategy implements WidgetRenderStrategy {

    private final JsonConfigParser jsonConfigParser;
    private final SemanticService semanticService;
    private final MongoTemplate mongoTemplate;
    private final N8nAIService n8nAIService;
    private final ObjectMapper objectMapper;

    @Autowired
    public AnomalyChartWidgetRenderStrategy(JsonConfigParser jsonConfigParser,
                                           SemanticService semanticService,
                                           MongoTemplate mongoTemplate,
                                           N8nAIService n8nAIService) {
        this.jsonConfigParser = jsonConfigParser;
        this.semanticService = semanticService;
        this.mongoTemplate = mongoTemplate;
        this.n8nAIService = n8nAIService;
        this.objectMapper = new ObjectMapper();
    }

    @Override
    public JsonNode render(WidgetConfig widgetConfig) {
        try {
            // Parse the widget configuration
            JsonNode config = jsonConfigParser.parse(widgetConfig.getConfig());
            
            // Extract the measure ID and time dimension from the configuration
            String measureId = jsonConfigParser.getStringValue(config, "measureId");
            String timeDimensionId = jsonConfigParser.getStringValue(config, "timeDimensionId");
            String n8nWorkflowUrl = jsonConfigParser.getStringValue(config, "n8nWorkflowUrl");
            
            // Get the measure from the semantic service
            Measure measure = semanticService.getMeasureById(measureId);
            
            if (measure == null) {
                throw new IllegalArgumentException("Measure not found with ID: " + measureId);
            }
            
            // Get the collection name and field names
            String collectionName = measure.getCollection();
            String measureField = measure.getField();
            String timeField = jsonConfigParser.getStringValue(config, "timeField");
            
            // Build and execute the aggregation pipeline for time series data
            GroupOperation groupOperation = Aggregation.group("$" + timeField)
                .sum("$" + measureField).as("value");
            
            SortOperation sortOperation = Aggregation.sort("_id");
            
            Aggregation aggregation = Aggregation.newAggregation(
                groupOperation,
                sortOperation
            );
            
            // Execute the aggregation
            AggregationResults<Map> results = mongoTemplate.aggregate(
                aggregation, collectionName, Map.class);
            
            // Transform the results into a time series format
            List<Map> mappedResults = results.getMappedResults();
            ArrayNode dataArray = objectMapper.createArrayNode();
            
            for (Map result : mappedResults) {
                ObjectNode dataPoint = objectMapper.createObjectNode();
                dataPoint.put("timestamp", String.valueOf(result.get("_id")));
                dataPoint.put("value", Double.parseDouble(String.valueOf(result.get("value"))));
                dataArray.add(dataPoint);
            }
            
            // Send the data to n8n for anomaly detection
            ObjectNode requestBody = objectMapper.createObjectNode();
            requestBody.set("timeSeriesData", dataArray);
            
            // Call the n8n workflow for anomaly detection
            JsonNode aiResponse = n8nAIService.callN8nWorkflow(n8nWorkflowUrl, requestBody);
            
            // Return the enriched data with anomaly flags
            return aiResponse;
            
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to parse widget configuration", e);
        }
    }

    @Override
    public String getWidgetType() {
        return "anomaly_chart";
    }
}