package com.example.memberapp.dto;

// 共通の処理結果を保持するDTO
public class CommonResult {

    private boolean success;
    private String message;

    public CommonResult() {
    }

    public CommonResult(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    // 成功可否を取得する
    public boolean isSuccess() {
        return success;
    }

    // 成功可否を設定する
    public void setSuccess(boolean success) {
        this.success = success;
    }

    // メッセージを取得する
    public String getMessage() {
        return message;
    }

    // メッセージを設定する
    public void setMessage(String message) {
        this.message = message;
    }
}