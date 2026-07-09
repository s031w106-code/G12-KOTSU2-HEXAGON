package com.example.memberapp.dto;

// ログイン情報を保持するDTO
public class LoginRequest {

    private String username;
    private String password;

    // ユーザ名を取得する
    public String getUsername() {
        return username;
    }

    // ユーザ名を設定する
    public void setUsername(String username) {
        this.username = username;
    }

    // パスワードを取得する
    public String getPassword() {
        return password;
    }

    // パスワードを設定する
    public void setPassword(String password) {
        this.password = password;
    }
}