package com.uni.autoweb.services.llm;

import java.util.Set;

public interface LlmModelCatalog {
    Set<String> get();

    default boolean has(String model) {
        return model != null && get().contains(model);
    }
}