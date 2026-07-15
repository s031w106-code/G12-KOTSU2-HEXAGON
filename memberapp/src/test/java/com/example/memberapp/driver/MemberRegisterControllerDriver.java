package com.example.memberapp.driver;

import com.example.memberapp.controller.MemberRegisterController;
import com.example.memberapp.dto.CommonResult;
import com.example.memberapp.dto.MemberRegisterRequest;
import com.example.memberapp.service.MemberRegisterService;
import com.example.memberapp.stub.MemberRegisterServiceStub;

public class MemberRegisterControllerDriver {

    public static void main(String[] args) {

        MemberRegisterService service = new MemberRegisterServiceStub();
        MemberRegisterController controller = new MemberRegisterController(service);

        MemberRegisterRequest request = new MemberRegisterRequest();
        request.username = "user";
        request.name = "岩手太郎";
        request.password = "password";
        request.email = "test@example.com";

        CommonResult result = controller.register(request);

        System.out.println("登録成功：" + result.success);
        System.out.println("メッセージ：" + result.message);
    }
}