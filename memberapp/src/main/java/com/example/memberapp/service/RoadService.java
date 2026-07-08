package com.example.memberapp.service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.ArrayList;
import com.example.memberapp.dto.RoadStatusDTO;

// 道路情報の処理を担当するService
@Service
public class RoadService {


     // 道路情報を取得する
    public List<RoadStatusDTO> getRoadStatus(){


        // 道路一覧を作成する
        List<RoadStatusDTO> list = new ArrayList<>();


        // テスト用の道路情報を作成する
        RoadStatusDTO road = new RoadStatusDTO();


        road.setRoadName("国道4号");

        road.setLatitude(39.7036);

        road.setLongitude(141.1527);


        list.add(road);


        return list;
    }
}