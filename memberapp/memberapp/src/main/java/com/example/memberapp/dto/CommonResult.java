package com.example.memberapp.dto;

// 処理結果を保持するDTO
public class CommonResult {
    public boolean success;
    public String message;

    public CommonResult(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public void setSuccess(boolean b) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setSuccess'");
    }

    public void setMessage(String string) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setMessage'");
    }
}