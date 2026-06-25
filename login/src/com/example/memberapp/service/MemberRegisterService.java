package com.example.memberapp.service;

import com.example.memberapp.dto.CommonResult;
import com.example.memberapp.dto.MemberRegisterRequest;

public interface MemberRegisterService {

    CommonResult register(MemberRegisterRequest request);
}