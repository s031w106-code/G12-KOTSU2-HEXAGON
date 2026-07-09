package com.example.memberapp.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.memberapp.dto.CommonResult;
import com.example.memberapp.dto.MemberRegisterRequest;
import com.example.memberapp.service.MemberRegisterService;



@RestController
@RequestMapping("/api/member")
public class MemberRegisterController {

    private final MemberRegisterService service;

    public MemberRegisterController(MemberRegisterService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public CommonResult register(@RequestBody MemberRegisterRequest request) {
        return service.register(request);
    }
}