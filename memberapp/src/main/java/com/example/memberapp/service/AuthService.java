package com.example.memberapp.service;

import com.example.memberapp.dto.AuthResult;

public interface AuthService {

    // ログイン認証を行う
    AuthResult authenticate(String username, String password);
}
