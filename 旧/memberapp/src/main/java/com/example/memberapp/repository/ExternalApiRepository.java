package com.example.memberapp.repository;

// SpringのRepositoryとして登録するためのimport
import org.springframework.stereotype.Repository;


// DTOを使用するためのimport
import com.example.memberapp.dto.MapDTO;
import com.example.memberapp.dto.LocationDTO;
import com.example.memberapp.dto.RoadStatusDTO;
import com.example.memberapp.dto.DangerDTO;

// 外部API通信を行うためのクラス
@Repository
public class ExternalApiRepository {


    // 地図APIから地図データを取得する処理
    public MapDTO getMapData(LocationDTO location){

        MapDTO map = new MapDTO();

        // 仮のズームレベルを設定
        map.setZoomLevel(13);


        return map;
    }


    // 道路状況APIから道路情報を取得する処理
    public RoadStatusDTO getRoadStatus(String area){


        RoadStatusDTO road = new RoadStatusDTO();


        // 仮の道路情報を設定
        road.setRoadName("国道4号");


        return road;
    }


    // 危険箇所APIから危険情報を取得する処理
    public DangerDTO getDangerInfo(String area){


        DangerDTO danger = new DangerDTO();


        // 仮の危険情報を設定
        danger.setDangerType("凍結");


        return danger;
    }
}