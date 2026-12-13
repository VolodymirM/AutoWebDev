package com.uni.autoweb.services.llm;

import org.springframework.stereotype.Service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

@Service
public class GeminiService implements LlmProvider {
    private final Client client;
    
    public GeminiService(Client client) {
        this.client = client;
    }

    @Override
    public String generate(String model, String prompt) {
        GenerateContentResponse response =
                client.models.generateContent(model, prompt, null);
        return response.text();
    }
}