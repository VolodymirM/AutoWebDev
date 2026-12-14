package com.uni.autoweb.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.uni.autoweb.dto.PostLogin;
import com.uni.autoweb.dto.PostUserRequest;
import com.uni.autoweb.model.User;
import com.uni.autoweb.services.UserService;


@RestController 
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public User postUser(@RequestBody PostUserRequest request) {
        return userService.register(request.username(), request.password());
    }

    @PostMapping("/login")
    public PostLogin login(@RequestBody PostUserRequest request) {
        String token = userService.verify(request.username(), request.password());
        return new PostLogin("Bearer", token);
    }
}