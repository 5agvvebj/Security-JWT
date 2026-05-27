package com.example.securityjwt.controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.Page;

import org.springframework.data.domain.PageRequest;

import org.springframework.web.bind.annotation.*;

import com.example.securityjwt.entity.User;

import com.example.securityjwt.repository.UserRepository;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository repository;

    @GetMapping
    public Page<User> getUsers(
            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "5")
            int size) {

        return repository.findAll(
                PageRequest.of(page, size));
    }

    @GetMapping("/search")
    public Page<User> searchUsers(

            @RequestParam String username,

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "5")
            int size) {

        return repository
                .findByUsernameContaining(
                        username,
                        PageRequest.of(page, size));
    }
}