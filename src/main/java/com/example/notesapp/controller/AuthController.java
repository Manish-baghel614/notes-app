package com.example.notesapp.controller;

import com.example.notesapp.dto.RegisterRequest;
import com.example.notesapp.entity.User;
import com.example.notesapp.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody RegisterRequest request) {
        return userService.register(request.getUsername(), request.getPassword());
    }
}
