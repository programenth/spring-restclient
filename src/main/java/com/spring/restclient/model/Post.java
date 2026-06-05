package com.spring.restclient.model;

public record Post(Long id, Long userId, String title, String body) {
}
