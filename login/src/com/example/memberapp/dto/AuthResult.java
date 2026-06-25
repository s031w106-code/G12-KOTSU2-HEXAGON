package com.example.memberapp.dto;

public class AuthResult {
    public boolean success;
    public String message;
    public MemberViewDTO member;

    public AuthResult(boolean success, String message, MemberViewDTO member) {
        this.success = success;
        this.message = message;
        this.member = member;
    }
}