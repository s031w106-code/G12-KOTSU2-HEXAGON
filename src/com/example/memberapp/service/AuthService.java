package com.example.memberapp.service;

import com.example.memberapp.dto.AuthResult;

public interface AuthService {

    AuthResult authenticate(String username, String password);
}
