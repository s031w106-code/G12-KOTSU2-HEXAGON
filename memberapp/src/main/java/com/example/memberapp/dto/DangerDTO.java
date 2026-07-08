package com.example.memberapp.dto;


// 危険箇所情報を画面へ渡すためのDTO
public class DangerDTO {


    // 危険の種類を保持する
    private String dangerType;


    // 危険度を保持する
    private String level;


    // 詳細情報を保持する
    private String detail;


    // 危険種別を取得する
    public String getDangerType(){

        return dangerType;

    }


    // 危険種別を設定する
    public void setDangerType(String dangerType){

        this.dangerType = dangerType;

    }


    // 危険度を取得する
    public String getLevel(){

        return level;

    }


    // 危険度を設定する
    public void setLevel(String level){

        this.level = level;

    }


    // 詳細情報を取得する
    public String getDetail(){

        return detail;

    }


    // 詳細情報を設定する
    public void setDetail(String detail){

        this.detail = detail;

    }

}