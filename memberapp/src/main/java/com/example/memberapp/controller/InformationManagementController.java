package com.example.memberapp.controller;

import java.util.List;

import com.example.memberapp.dto.CommonResult;
import com.example.memberapp.dto.InformationDTO;
import com.example.memberapp.dto.InformationRegisterRequest;
import com.example.memberapp.dto.InformationUpdateRequest;
import com.example.memberapp.service.InformationManagementService;

public class InformationManagementController {

    private final InformationManagementService service;

    public InformationManagementController(InformationManagementService service) {
        this.service = service;
    }

    // 情報一覧を取得する
    public List<InformationDTO> getList() {
        return service.getList();
    }

    // 情報詳細を取得する
    public InformationDTO getDetail(Long id) {
        return service.getDetail(id);
    }

    // 情報を登録する
    public CommonResult register(InformationRegisterRequest request) {
        return service.register(request);
    }

    // 情報を更新する
    public CommonResult update(InformationUpdateRequest request) {
        return service.update(request);
    }

    // 情報を削除する
    public CommonResult delete(Long id) {
        return service.delete(id);
    }
}