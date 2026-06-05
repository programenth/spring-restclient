package com.spring.restclient.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.spring.restclient.model.Post;
import com.spring.restclient.service.PostService;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping
    public List<Post> getPostsByUser(@RequestParam Long userId) {
        return postService.getPostsByUser(userId);
    }

    @GetMapping("/search")
    public List<Post> search(@RequestParam Long userId, @RequestParam String titleLike) {
        return postService.searchPosts(userId, titleLike);
    }

    @GetMapping("/{id}")
    public Post getPost(@PathVariable Long id) {
        return postService.getPost(id);
    }

    @PostMapping
    public Post createPost(@RequestBody Post post) {
        return postService.createPost(post, UUID.randomUUID().toString(), UUID.randomUUID().toString());
    }
}
