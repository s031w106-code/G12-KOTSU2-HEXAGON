package com.example.memberapp.dto;
// 地図上の位置情報を保持するDTO

public class LocationDTO {

    private double latitude;
    private double longitude;

    // 緯度を取得する
    public double getLatitude() {
        return latitude;
    }

    // 緯度を設定する
    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    // 経度を取得する
    public double getLongitude() {
        return longitude;
    }

    // 経度を設定する
    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }
}