package com.spring.restclient.service;

import java.util.List;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.spring.restclient.model.Post;

@Service
public class PostService {

    private static final ParameterizedTypeReference<List<Post>> POST_LIST_TYPE =
            new ParameterizedTypeReference<>() {};

    private final RestClient restClient;

    public PostService(RestClient jsonPlaceholderRestClient) {
        this.restClient = jsonPlaceholderRestClient;
    }

    public List<Post> getPostsByUser(Long userId) {
        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/posts")
                        .queryParam("userId", userId)
                        .build())
                .retrieve()
                .body(POST_LIST_TYPE);
    }

    public List<Post> searchPosts(Long userId, String titleLike) {
        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/posts")
                        .queryParam("userId", userId)
                        .queryParam("title_like", titleLike)
                        .build())
                .retrieve()
                .body(POST_LIST_TYPE);
    }

    public Post getPost(Long id) {
        return restClient.get()
                .uri("/posts/{id}", id)
                .retrieve()
                .body(Post.class);
    }

    public Post createPost(Post post, String requestId, String traceId) {
        return restClient.post()
                .uri("/posts")
                .contentType(MediaType.APPLICATION_JSON)
                .headers(headers -> {
                    headers.set("X-Request-Id", requestId);
                    headers.set("X-Trace-Id", traceId);
                    headers.set("X-Source", "restclient-demo");
                })
                .body(post)
                .retrieve()
                .body(Post.class);
    }
}
