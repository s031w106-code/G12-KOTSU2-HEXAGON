package com.example.memberapp.controller;

import com.example.memberapp.dto.CommonResult;
import com.example.memberapp.dto.MemberRegisterRequest;
import com.example.memberapp.service.MemberRegisterService;

public class MemberRegisterController {

    private final MemberRegisterService service;

    public MemberRegisterController(MemberRegisterService service) {
        this.service = service;
    }

    public CommonResult register(MemberRegisterRequest request) {
        return service.register(request);
    }
}