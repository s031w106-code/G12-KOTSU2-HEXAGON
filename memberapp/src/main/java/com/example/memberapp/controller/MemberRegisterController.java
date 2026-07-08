package com.example.memberapp.controller;

import org.springframework.web.bind.annotation.*;

import com.example.memberapp.dto.CommonResult;
import com.example.memberapp.dto.MemberRegisterRequest;
import com.example.memberapp.service.MemberRegisterService;

// 会員登録APIを提供するコントローラ
@RestController
@RequestMapping("/register")
@CrossOrigin(origins = "*")
public class MemberRegisterController {

    private final MemberRegisterService service;

    public MemberRegisterController(MemberRegisterService service) {
        this.service = service;
    }

    // 会員登録を行う
    @PostMapping
    public CommonResult register(@RequestBody MemberRegisterRequest request) {
        return service.register(request);
    }
}