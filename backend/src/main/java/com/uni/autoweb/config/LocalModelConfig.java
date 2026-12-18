package com.uni.autoweb.config;

import java.net.http.HttpClient;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

@Configuration
public class LocalModelConfig {
    @Bean
    public RestClient localModelRestClient(RestClient.Builder builder) {
        return builder
                .requestFactory(new JdkClientHttpRequestFactory(
                        HttpClient.newBuilder()
                                .version(HttpClient.Version.HTTP_1_1)
                                .build()))
                .baseUrl("http://127.0.0.1:8000")
                .build();
    }
}