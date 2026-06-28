package com.example.chat.controller;

import com.example.chat.dto.UserResponse;
import com.example.chat.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserResponse> users() {
        return userService.listUsers();
    }

    @GetMapping("/{id}")
    public UserResponse user(@PathVariable Long id) {
        return userService.findUser(id);
    }

    @GetMapping("/online")
    public List<UserResponse> onlineUsers() {
        return userService.onlineUsers();
    }
}
