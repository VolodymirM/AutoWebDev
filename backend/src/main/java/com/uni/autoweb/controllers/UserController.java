package com.uni.autoweb.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.uni.autoweb.dto.Login;
import com.uni.autoweb.dto.PostUser;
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
    public PostUser postUser(@RequestBody PostUserRequest request) {
        User user = userService.register(request.username(), request.password());
        return new PostUser(user.getId(), user.getUsername());
    }

    @PostMapping("/login")
    public Login login(@RequestBody PostUserRequest request) {
        String token = userService.verify(request.username(), request.password());
        return new Login("Bearer", token);
    }
}