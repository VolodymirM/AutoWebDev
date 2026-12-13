package com.uni.autoweb.services.llm;

public interface LlmProvider {
    String generate(String model, String prompt);
}
