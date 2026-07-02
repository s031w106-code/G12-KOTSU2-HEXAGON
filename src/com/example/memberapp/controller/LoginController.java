package com.example.memberapp.controller;

import com.example.memberapp.dto.AuthResult;
import com.example.memberapp.service.AuthService;

public class LoginController {

    private final AuthService authService;

    public LoginController(AuthService authService) {
        this.authService = authService;
    }

    public AuthResult login(String username, String password) {
        return authService.authenticate(username, password);
    }
}