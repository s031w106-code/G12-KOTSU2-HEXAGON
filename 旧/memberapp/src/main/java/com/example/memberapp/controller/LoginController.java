package com.example.memberapp.controller;

import org.springframework.web.bind.annotation.*;

import com.example.memberapp.dto.LoginRequest;
import com.example.memberapp.dto.AuthResult;
import com.example.memberapp.service.AuthService;

// ログイン機能を提供するコントローラ
@RestController
@RequestMapping("/login")
public class LoginController {

    private final AuthService authService;

    public LoginController(AuthService authService) {
        this.authService = authService;
    }

    // ログイン認証を行う
    @PostMapping
    public AuthResult login(@RequestBody LoginRequest request) {

        return authService.authenticate(
                request.getUsername(),
                request.getPassword());
    }
    // 動作確認用
    @GetMapping("/test")
    public String test() {
        return "Login API OK!";
}
}