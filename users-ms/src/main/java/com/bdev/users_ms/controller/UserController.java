package com.bdev.users_ms.controller;

import com.bdev.users_ms.dto.GetPostDTO;
import com.bdev.users_ms.dto.UserDTO;
import com.bdev.users_ms.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/posts")
    public UserDTO getUserPosts(@RequestParam Long userId) {
        return userService.getUserPosts(userId);
    }
}
