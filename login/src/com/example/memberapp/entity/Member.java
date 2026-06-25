package com.example.memberapp.entity;

import com.example.memberapp.enumtype.MemberStatus;
import com.example.memberapp.enumtype.Role;

public class Member {

    private Long memberId;
    private String username;
    private String name;
    private String passwordHash;
    private String email;
    private Role role;
    private MemberStatus status;

    public Member() {}

    public Long getMemberId() { return memberId; }
    public void setMemberId(Long memberId) { this.memberId = memberId; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    public MemberStatus getStatus() { return status; }
    public void setStatus(MemberStatus status) { this.status = status; }
}