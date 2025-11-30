package com.example.cloud.domain.post.controller;

import com.example.cloud.domain.post.dto.request.PostCreateRequest;
import com.example.cloud.domain.post.dto.response.PostResponse;
import com.example.cloud.domain.post.service.PostService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
@CrossOrigin("*")
public class PostController {

    private final PostService service;

    public PostController(PostService service) {
        this.service = service;
    }

    @GetMapping
    public List<PostResponse> list() {
        return service.list();
    }

    @PostMapping
    public PostResponse create(@RequestBody PostCreateRequest req) {
        return service.create(req);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}