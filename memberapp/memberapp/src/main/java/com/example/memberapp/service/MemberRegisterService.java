package com.example.memberapp.service;

import com.example.memberapp.dto.CommonResult;
import com.example.memberapp.dto.MemberRegisterRequest;

public interface MemberRegisterService {

    // 会員登録を行う
    CommonResult register(MemberRegisterRequest request);
}