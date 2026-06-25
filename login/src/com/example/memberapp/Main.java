package com.example.memberapp;

import com.example.memberapp.dto.*;
import com.example.memberapp.repository.*;
import com.example.memberapp.service.*;


public class Main {

    public static void main(String[] args) {

        MemberRepository repo = new MemberRepositoryImpl();

        MemberRegisterService service =
                new MemberRegisterServiceImpl(repo);

        MemberRegisterRequest req = new MemberRegisterRequest();
        req.username = "taro";
        req.name = "太郎";
        req.password = "1234";
        req.email = "taro@test.com";

        CommonResult result = service.register(req);
        System.out.println(result.message);

        MemberRegisterRequest req2 = new MemberRegisterRequest();
        req2.username = "tanaka";
        req2.name = "太郎";
        req2.password = "1234";
        req2.email = "tanaka@test.com";

        CommonResult result2 = service.register(req2);

        System.out.println(result2.message);
    }
}