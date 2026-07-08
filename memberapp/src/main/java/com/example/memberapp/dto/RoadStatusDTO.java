package com.example.memberapp.dto;
// 道路状況を画面へ渡すためのDTO
public class RoadStatusDTO {

       private String roadName;

    private double latitude;

    private double longitude;


    // 道路名を取得する
    public String getRoadName(){
        return roadName;
    }


    // 道路名を設定する
    public void setRoadName(String roadName){
        this.roadName = roadName;
    }


    // 緯度を取得する
    public double getLatitude(){
        return latitude;
    }


    // 緯度を設定する
    public void setLatitude(double latitude){
        this.latitude = latitude;
    }


    // 経度を取得する
    public double getLongitude(){
        return longitude;
    }


    // 経度を設定する
    public void setLongitude(double longitude){
        this.longitude = longitude;
    }
}