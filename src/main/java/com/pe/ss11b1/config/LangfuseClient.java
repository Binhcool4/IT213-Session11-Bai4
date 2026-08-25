package com.pe.ss11b1.config;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class LangfuseClient {

    private final String host;
    private final String publicKey;
    private final String secretKey;
    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    public LangfuseClient(String host, String publicKey, String secretKey) {
        this.host = host;
        this.publicKey = publicKey;
        this.secretKey = secretKey;
        this.restTemplate = new RestTemplate();
        this.objectMapper = new ObjectMapper();
    }

    public String getPrompt(String promptName, String label) {
        try {
            String url = String.format("%s/api/public/v2/prompts/%s?label=%s", host, promptName, label);

            HttpHeaders headers = new HttpHeaders();
            String auth = publicKey + ":" + secretKey;
            String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes(StandardCharsets.UTF_8));
            headers.set("Authorization", "Basic " + encodedAuth);

            HttpEntity<Void> requestEntity = new HttpEntity<>(headers);
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, requestEntity, String.class);

            JsonNode root = objectMapper.readTree(response.getBody());
            return root.path("prompt").asText();
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch prompt from Langfuse Server: " + e.getMessage(), e);
        }
    }
}
