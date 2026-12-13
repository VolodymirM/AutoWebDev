package com.uni.autoweb.services.llm;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import tools.jackson.databind.JsonNode;

@Service
public class GroqService implements LlmProvider {
    private final RestClient groqClient;

    public GroqService(RestClient groqClient) {
        this.groqClient = groqClient;
    }

    @Override
    public String generate(String model, String prompt) {
        Map<String, Object> requestBody = Map.of(
                "model", model,
                "messages", List.of(Map.of("role", "user", "content", prompt)));

        JsonNode response = groqClient.post()
                .uri("/chat/completions")
                .body(requestBody)
                .retrieve()
                .body(JsonNode.class);

        JsonNode content = response == null
                ? null
                : response.path("choices").path(0).path("message").path("content");
        if (content == null || !content.isString()) {
            throw new IllegalStateException("Groq API response did not contain message content");
        }

        return content.asString();
    }
}
