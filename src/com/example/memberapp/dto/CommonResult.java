package com.example.memberapp.dto;

public class CommonResult {
    public boolean success;
    public String message;

    public CommonResult(boolean success, String message) {
        this.success = success;
        this.message = message;
    }
}