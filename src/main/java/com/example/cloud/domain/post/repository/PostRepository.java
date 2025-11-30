package com.example.cloud.domain.post.repository;

import com.example.cloud.domain.post.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Long> {
}