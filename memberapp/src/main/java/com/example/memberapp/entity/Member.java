package com.example.memberapp.entity;

import com.example.memberapp.enumtype.MemberStatus;
import com.example.memberapp.enumtype.Role;

// 会員情報を管理するエンティティ
public class Member {

    private Long memberId;
    private String username;
    private String name;
    private String passwordHash;
    private String email;
    private Role role;
    private MemberStatus status;

    // デフォルトコンストラクタ
    public Member() {}

    // 会員IDを取得する
    public Long getMemberId() { return memberId; }
    // 会員IDを設定する
    public void setMemberId(Long memberId) { this.memberId = memberId; }

    // ユーザ名を取得する
    public String getUsername() { return username; }
    // ユーザ名を設定する
    public void setUsername(String username) { this.username = username; }

    // 氏名を取得する
    public String getName() { return name; }
    // 氏名を設定する
    public void setName(String name) { this.name = name; }

    // パスワードハッシュを取得する
    public String getPasswordHash() { return passwordHash; }
    // パスワードハッシュを設定する
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    // メールアドレスを取得する
    public String getEmail() { return email; }
    // メールアドレスを設定する
    public void setEmail(String email) { this.email = email; }

    // 権限を取得する
    public Role getRole() { return role; }
    // 権限を設定する
    public void setRole(Role role) { this.role = role; }

    // 会員状態を取得する
    public MemberStatus getStatus() { return status; }
    // 会員状態を設定する
    public void setStatus(MemberStatus status) { this.status = status; }
}