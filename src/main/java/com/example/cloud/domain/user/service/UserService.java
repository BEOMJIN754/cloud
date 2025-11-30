package com.example.cloud.domain.user.service;

import com.example.cloud.domain.user.dto.request.UserLoginRequest;
import com.example.cloud.domain.user.dto.request.UserRegisterRequest;
import com.example.cloud.domain.user.dto.response.UserResponse;
import com.example.cloud.domain.user.entity.User;
import com.example.cloud.domain.user.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public UserResponse register(UserRegisterRequest req) {
        User user = new User();
        user.setUsername(req.getUsername());
        user.setPassword(req.getPassword());
        User saved = repository.save(user);
        return new UserResponse(saved.getId(), saved.getUsername());
    }

    public boolean login(UserLoginRequest req) {
        return repository.findByUsername(req.getUsername())
                .map(u -> u.getPassword().equals(req.getPassword()))
                .orElse(false);
    }
}