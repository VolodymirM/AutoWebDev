package com.uni.autoweb.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class LocalModelConfig {
    @Bean
    public RestClient localModelRestClient(RestClient.Builder builder) {
        return builder
                .baseUrl("http://127.0.0.1:8000")
                .build();
    }
}