package com.example.memberapp.dto;

// 会員登録情報を保持するDTO
public class MemberRegisterRequest {

    private String username;
    private String name;
    private String password;
    private String email;

    // ユーザ名を取得する
    public String getUsername() {
        return username;
    }

    // ユーザ名を設定する
    public void setUsername(String username) {
        this.username = username;
    }

    // 氏名を取得する
    public String getName() {
        return name;
    }

    // 氏名を設定する
    public void setName(String name) {
        this.name = name;
    }

    // パスワードを取得する
    public String getPassword() {
        return password;
    }

    // パスワードを設定する
    public void setPassword(String password) {
        this.password = password;
    }

    // メールアドレスを取得する
    public String getEmail() {
        return email;
    }

    // メールアドレスを設定する
    public void setEmail(String email) {
        this.email = email;
    }
}