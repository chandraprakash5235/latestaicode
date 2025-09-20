package com.dashboard.analytics.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

/**
 * Service for interacting with n8n AI workflows
 */
@Service
public class N8nAIService {
    
    private static final Logger logger = LoggerFactory.getLogger(N8nAIService.class);
    
    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;
    
    @Autowired
    public N8nAIService(RestTemplate restTemplate, ObjectMapper objectMapper) {
        this.restTemplate = restTemplate;
        this.objectMapper = objectMapper;
    }
    
    /**
     * Call an n8n workflow with the provided data
     * 
     * @param workflowUrl the URL of the n8n workflow webhook
     * @param data the data to send to the workflow
     * @return the response from the workflow as a JsonNode
     */
    public JsonNode callN8nWorkflow(String workflowUrl, JsonNode data) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            
            HttpEntity<String> request = new HttpEntity<>(data.toString(), headers);
            
            logger.info("Calling n8n workflow at: {}", workflowUrl);
            ResponseEntity<String> response = restTemplate.postForEntity(workflowUrl, request, String.class);
            
            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                logger.info("Successfully received response from n8n workflow");
                return objectMapper.readTree(response.getBody());
            } else {
                logger.error("Failed to get successful response from n8n workflow. Status: {}", response.getStatusCode());
                throw new RuntimeException("Failed to get successful response from n8n workflow");
            }
        } catch (Exception e) {
            logger.error("Error calling n8n workflow", e);
            throw new RuntimeException("Error calling n8n workflow: " + e.getMessage(), e);
        }
    }
}