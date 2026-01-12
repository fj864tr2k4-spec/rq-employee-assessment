package com.reliaquest.api.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class ClientConfig {

    @Value("${backend.base.url}")
    private String employeeApiBaseUrl;

    @Bean
    public RestClient employeeClient() {
        return RestClient.builder()
                .baseUrl(employeeApiBaseUrl)
                .defaultHeader("Content-Type", "application/json")
                .build();
    }
}
