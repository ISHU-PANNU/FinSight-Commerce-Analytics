package com.ishu.finsight.controller;

import com.ishu.finsight.dto.RegisterRequest;
import com.ishu.finsight.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import com.ishu.finsight.dto.ApiResponse;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ApiResponse register(@Valid @RequestBody RegisterRequest request) {
        return userService.register(request);
    }
}