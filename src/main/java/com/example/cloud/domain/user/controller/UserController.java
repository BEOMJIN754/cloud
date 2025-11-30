package com.example.cloud.domain.user.controller;

import com.example.cloud.domain.user.dto.request.UserLoginRequest;
import com.example.cloud.domain.user.dto.request.UserRegisterRequest;
import com.example.cloud.domain.user.dto.response.UserResponse;
import com.example.cloud.domain.user.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@CrossOrigin("*")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public UserResponse register(@RequestBody UserRegisterRequest req) {
        return service.register(req);
    }

    @PostMapping("/login")
    public boolean login(@RequestBody UserLoginRequest req) {
        return service.login(req);
    }
}