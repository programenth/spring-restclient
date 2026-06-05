package com.spring.restclient.config;

import java.time.Duration;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("jsonplaceholder")
public record JsonPlaceholderProperties(
        String baseUrl,
        Duration connectTimeout,
        Duration readTimeout,
        String clientName) {
}
