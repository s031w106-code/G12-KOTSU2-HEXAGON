package com.example.memberapp.dto;
// 地図表示に必要な情報をまとめるDTO

public class MapDTO {

    private LocationDTO currentLocation;
    private int zoomLevel;

    // 現在位置を取得する
    public LocationDTO getCurrentLocation() {
        return currentLocation;
    }

    // 現在位置を設定する
    public void setCurrentLocation(LocationDTO location) {
        this.currentLocation = location;
    }

    // ズーム倍率を取得する
    public int getZoomLevel() {
        return zoomLevel;
    }

    // ズーム倍率を設定する
    public void setZoomLevel(int zoomLevel) {
        this.zoomLevel = zoomLevel;
    }
}
