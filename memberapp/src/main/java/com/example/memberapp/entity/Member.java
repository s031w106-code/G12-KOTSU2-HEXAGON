package com.example.memberapp.entity;

import com.example.memberapp.enumtype.MemberStatus;
import com.example.memberapp.enumtype.Role;

// 会員情報を管理するエンティティ
public class Member {

    private Long member_id;        // 会員ID
    private String username;       // ユーザ名
    private String name;           // 氏名
    private String password_hash;  // パスワードハッシュ
    private String email;          // メールアドレス
    private Role role;             // 権限
    private MemberStatus status;   // 会員状態

    // デフォルトコンストラクタ
    public Member() {}

    // 会員IDを取得する
    public Long getMember_id() { return member_id; }
    // 会員IDを設定する
    public void setMember_id(Long member_id) { this.member_id = member_id; }

    // ユーザ名を取得する
    public String getUsername() { return username; }
    // ユーザ名を設定する
    public void setUsername(String username) { this.username = username; }

    // 氏名を取得する
    public String getName() { return name; }
    // 氏名を設定する
    public void setName(String name) { this.name = name; }

    // パスワードハッシュを取得する
    public String getPassword_hash() { return password_hash; }
    // パスワードハッシュを設定する
    public void setPassword_hash(String password_hash) { this.password_hash = password_hash; }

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
