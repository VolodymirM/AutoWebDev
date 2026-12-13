package com.uni.autoweb.services.llm;

import java.util.Set;

import org.springframework.stereotype.Service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

@Service
public class GeminiService implements LlmProvider {
    private final Client client;
    
    public GeminiService(Client client) {
        this.client = client;
    }

    public static final class Models implements LlmModelCatalog {
        private static final Set<String> MODEL_IDS = Set.of(
                "gemini-4-hydrogen",
                "gemini-3.8-flash",
                "gemini-3.6-flash",
                "gemini-3.5-flash-lite",
                "gemini-3.1-flash-lite"
        );

        @Override
        public Set<String> get() {
            return MODEL_IDS;
        }
    }
    
    @Override
    public String generate(String model, String prompt) {
        GenerateContentResponse response =
                client.models.generateContent(model, prompt, null);
        return response.text();
    }
}