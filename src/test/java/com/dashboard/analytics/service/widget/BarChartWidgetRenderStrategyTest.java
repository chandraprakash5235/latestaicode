package com.dashboard.analytics.service.widget;

import com.dashboard.analytics.model.Dimension;
import com.dashboard.analytics.model.Measure;
import com.dashboard.analytics.model.WidgetConfig;
import com.dashboard.analytics.service.SemanticService;
import com.dashboard.analytics.util.JsonConfigParser;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.AggregationResults;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;

class BarChartWidgetRenderStrategyTest {

    @Mock
    private JsonConfigParser jsonConfigParser;

    @Mock
    private SemanticService semanticService;

    @Mock
    private MongoTemplate mongoTemplate;

    @Mock
    private AggregationResults<Map> aggregationResults;

    private BarChartWidgetRenderStrategy strategy;
    private ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        strategy = new BarChartWidgetRenderStrategy(jsonConfigParser, semanticService, mongoTemplate);
    }

    @Test
    void testGetWidgetType() {
        assertEquals("bar_chart", strategy.getWidgetType());
    }

    @Test
    void testRender() throws Exception {
        // Setup test data
        WidgetConfig widgetConfig = new WidgetConfig();
        widgetConfig.setConfig("{\"measureId\":\"sales\",\"dimensionId\":\"category\"}");

        // Mock JsonConfigParser
        JsonNode mockConfig = objectMapper.readTree("{\"measureId\":\"sales\",\"dimensionId\":\"category\"}");
        when(jsonConfigParser.parse(anyString())).thenReturn(mockConfig);
        when(jsonConfigParser.getStringValue(any(JsonNode.class), eq("measureId"))).thenReturn("sales");
        when(jsonConfigParser.getStringValue(any(JsonNode.class), eq("dimensionId"))).thenReturn("category");

        // Mock SemanticService
        Measure measure = new Measure();
        measure.setId("sales");
        measure.setName("Sales");
        measure.setCollection("sales_data");
        measure.setField("amount");
        measure.setAggregationType("sum");
        when(semanticService.getMeasureById("sales")).thenReturn(measure);

        Dimension dimension = new Dimension();
        dimension.setId("category");
        dimension.setName("Category");
        dimension.setCollection("sales_data");
        dimension.setField("product_category");
        when(semanticService.getDimensionById("category")).thenReturn(dimension);

        // Mock MongoDB results
        List<Map> results = new ArrayList<>();
        Map<String, Object> result1 = new HashMap<>();
        result1.put("_id", "Electronics");
        result1.put("value", 1500.0);
        results.add(result1);

        Map<String, Object> result2 = new HashMap<>();
        result2.put("_id", "Clothing");
        result2.put("value", 1200.0);
        results.add(result2);

        when(aggregationResults.getMappedResults()).thenReturn(results);
        when(mongoTemplate.aggregate(any(Aggregation.class), anyString(), eq(Map.class)))
                .thenReturn(aggregationResults);

        // Execute the method
        JsonNode result = strategy.render(widgetConfig);

        // Verify the result
        assertTrue(result.isArray());
        ArrayNode arrayNode = (ArrayNode) result;
        assertEquals(2, arrayNode.size());
        
        assertEquals("Electronics", arrayNode.get(0).get("category").asText());
        assertEquals(1500.0, arrayNode.get(0).get("value").asDouble());
        
        assertEquals("Clothing", arrayNode.get(1).get("category").asText());
        assertEquals(1200.0, arrayNode.get(1).get("value").asDouble());
    }
}