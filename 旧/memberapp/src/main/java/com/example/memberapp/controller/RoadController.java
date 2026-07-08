package com.example.memberapp.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import com.example.memberapp.service.*;
import com.example.memberapp.dto.RoadStatusDTO;
import java.util.List;

// 道路状況を提供するController
@RestController
@RequestMapping("/road")
public class RoadController {


    private final RoadService roadService;


    // Serviceを受け取る
    public RoadController(RoadService roadService){
        this.roadService = roadService;
    }


    // 道路状況一覧を取得するAPI
    @GetMapping
    public List<RoadStatusDTO> getRoad(){

        // 道路情報取得処理を呼び出す
        return roadService.getRoadStatus();

    }
}