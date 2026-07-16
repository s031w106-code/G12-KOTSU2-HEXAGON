package com.example.memberapp.stub;

import com.example.memberapp.dto.AuthResult;
import com.example.memberapp.service.AuthService;

public class AuthServiceStub implements AuthService {

    @Override
    public AuthResult authenticate(String username, String password) {

        if ("test".equals(username) && "password".equals(password)) {
            return new AuthResult(true, "ログイン成功", null);
        }

        return new AuthResult(false, "ログイン失敗", null);
    }
}