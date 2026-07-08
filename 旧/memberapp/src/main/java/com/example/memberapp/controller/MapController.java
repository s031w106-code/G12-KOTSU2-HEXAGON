package com.example.memberapp.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import com.example.memberapp.dto.MapDTO;

// 地図情報を提供するController
@RestController
@RequestMapping("/map")
public class MapController {


    // 地図表示情報を取得するAPI
    @GetMapping
    public MapDTO getMap(){

        MapDTO map = new MapDTO();

        // 初期ズーム倍率を設定
        map.setZoomLevel(13);

        return map;
    }
}