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
        return service.search(condition);
    }

    public MemberViewDTO detail(Long id) {
        return service.getDetail(id);
    }

    public CommonResult update(MemberUpdateRequest request) {
        return service.update(request);
    }

    public CommonResult delete(Long id) {
        return service.delete(id);
    }
}