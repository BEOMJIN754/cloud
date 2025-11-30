package com.example.cloud.domain.post.dto.response;

public class PostResponse {
    private Long id;
    private String content;

    public PostResponse(Long id, String content) {
        this.id = id;
        this.content = content;
    }

    public Long getId() { return id; }
    public String getContent() { return content; }
}
