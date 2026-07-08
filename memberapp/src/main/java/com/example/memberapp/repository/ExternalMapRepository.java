package com.example.memberapp.repository;

import org.springframework.stereotype.Repository;

// 国土地理院地図を取得するRepository
@Repository
public class ExternalMapRepository {


    // 地図タイルURLを取得する処理
    public String getMapTileUrl(){

        // '© 国土地理院'
        return 
        "https://cyberjapandata.gsi.go.jp/xyz/std/{z}/{x}/{y}.png";

    }

}