package com.uni.autoweb.services.llm;

import java.util.Map;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import tools.jackson.databind.JsonNode;

@Service
public class LocalModelService implements LlmProvider {
    private static final int MAX_NEW_TOKENS = 1024;
    private static final double TEMPERATURE = 0.7;

    private final RestClient restClient;

    public LocalModelService(
            @Qualifier("localModelRestClient") RestClient restClient) {
        this.restClient = restClient;
    }

    public String generate(String prompt) {
        return generate(null, prompt);
    }

    @Override
    public String generate(String model, String prompt) {
        Map<String, Object> requestBody = Map.of(
                "prompt", prompt,
                "max_new_tokens", MAX_NEW_TOKENS,
                "temperature", TEMPERATURE);

        JsonNode response = restClient.post()
            .uri("/generate")
            .contentType(MediaType.APPLICATION_JSON)
            .body(requestBody)
            .retrieve()
            .body(JsonNode.class);

        JsonNode content = response == null ? null : response.path("response");
        if (content == null || !content.isString()) {
            throw new IllegalStateException(
                    "Local model response did not contain a string 'response' field");
        }

        return content.asString();
    }
}