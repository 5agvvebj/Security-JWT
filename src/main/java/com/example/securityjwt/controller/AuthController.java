package com.example.securityjwt.controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import com.example.securityjwt.dto.AuthRequest;
import com.example.securityjwt.dto.AuthResponse;

import com.example.securityjwt.entity.User;

import com.example.securityjwt.service.UserService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public String register(
            @RequestBody User user) {

        return service.register(user);
    }

    @PostMapping("/login")
    public AuthResponse login(
            @RequestBody AuthRequest request) {

        return service.login(request);
    }
}