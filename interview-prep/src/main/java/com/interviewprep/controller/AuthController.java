package com.interviewprep.controller;

import com.interviewprep.entity.User;
import com.interviewprep.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.interviewprep.dto.LoginRequest;
import com.interviewprep.dto.LoginResponse;
import com.interviewprep.dto.RegisterRequest;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
public User registerUser(
        @Valid @RequestBody RegisterRequest request
) {

    return authService.registerUser(request);
}
    @PostMapping("/login")
public LoginResponse loginUser(@RequestBody LoginRequest request) {

    return authService.loginUser(request);
}
}