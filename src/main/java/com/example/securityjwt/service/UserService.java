package com.example.securityjwt.service;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.authentication.AuthenticationManager;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.stereotype.Service;

import com.example.securityjwt.dto.AuthRequest;
import com.example.securityjwt.dto.AuthResponse;

import com.example.securityjwt.entity.User;

import com.example.securityjwt.repository.UserRepository;

import com.example.securityjwt.security.JwtService;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private AuthenticationManager manager;

    public String register(User user) {

        if (repository.findByUsername(
                user.getUsername()).isPresent()) {

            return "Username already exists";
        }

        user.setPassword(
                encoder.encode(user.getPassword()));

        repository.save(user);

        return "User Registered Successfully";
    }

    public AuthResponse login(AuthRequest request) {

        manager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()));

        String token =
                jwtService.generateToken(
                        request.getUsername());

        return new AuthResponse(token);
    }
}