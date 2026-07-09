package com.example.memberapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.memberapp.dto.RoadStatusDTO;
import com.example.memberapp.repository.RoadRepository;

@Service
public class RoadService {

    private final RoadRepository repository;

    public RoadService(RoadRepository repository){

        this.repository = repository;

    }

    public List<RoadStatusDTO> getRoadStatus(){

        return repository.findAll();

    }

}