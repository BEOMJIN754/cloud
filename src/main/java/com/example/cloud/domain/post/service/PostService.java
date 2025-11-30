package com.example.cloud.domain.post.service;

import com.example.cloud.domain.post.dto.request.PostCreateRequest;
import com.example.cloud.domain.post.dto.response.PostResponse;
import com.example.cloud.domain.post.entity.Post;
import com.example.cloud.domain.post.repository.PostRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {

    private final PostRepository repository;

    public PostService(PostRepository repository) {
        this.repository = repository;
    }

    public PostResponse create(PostCreateRequest req) {
        Post post = new Post();
        post.setContent(req.getContent());
        Post saved = repository.save(post);
        return new PostResponse(saved.getId(), saved.getContent());
    }

    public List<PostResponse> list() {
        return repository.findAll()
                .stream()
                .map(p -> new PostResponse(p.getId(), p.getContent()))
                .toList();
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}