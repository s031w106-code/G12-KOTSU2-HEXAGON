package com.example.memberapp.controller;

import java.util.List;

import com.example.memberapp.dto.CommonResult;
import com.example.memberapp.dto.MemberSearchCondition;
import com.example.memberapp.dto.MemberUpdateRequest;
import com.example.memberapp.dto.MemberViewDTO;
import com.example.memberapp.service.MemberManagementService;

public class MemberManagementController {

    private final MemberManagementService service;

    public MemberManagementController(MemberManagementService service) {
        this.service = service;
    }

    public List<MemberViewDTO> search(MemberSearchCondition condition) {
        // 条件に一致する会員を検索する
        return service.search(condition);
    }

    public MemberViewDTO detail(Long id) {
        // 会員情報を取得する
        return service.getDetail(id);
    }

    public CommonResult update(MemberUpdateRequest request) {
        // 会員情報を更新する
        return service.update(request);
    }

    public CommonResult delete(Long id) {
        // 会員情報を削除する
        return service.delete(id);
    }
}