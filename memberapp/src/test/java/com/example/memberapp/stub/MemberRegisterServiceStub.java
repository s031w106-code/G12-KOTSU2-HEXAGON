package com.example.memberapp.stub;

import com.example.memberapp.dto.CommonResult;
import com.example.memberapp.dto.MemberRegisterRequest;
import com.example.memberapp.service.MemberRegisterService;

public class MemberRegisterServiceStub implements MemberRegisterService {

    @Override
    public CommonResult register(MemberRegisterRequest request) {

        if ("user".equals(request.username)) {
            return new CommonResult(false, "ユーザ名が既に使われています");
        }

        return new CommonResult(true, "会員登録成功");
    }
}