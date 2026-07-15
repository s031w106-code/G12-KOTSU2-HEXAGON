package com.example.memberapp.driver;

import com.example.memberapp.dto.CommonResult;
import com.example.memberapp.dto.MemberRegisterRequest;
import com.example.memberapp.entity.Member;
import com.example.memberapp.repository.MemberRepository;
import com.example.memberapp.service.MemberRegisterServiceImpl;
import com.example.memberapp.stub.MemberRepositoryStub;

public class MemberRegisterDriver {

    public static void main(String[] args) {

        MemberRepository repository = new MemberRepositoryStub();
        MemberRegisterServiceImpl service = new MemberRegisterServiceImpl(repository);

        
        // テスト用の既存会員を登録
        Member member = new Member();
        member.setUsername("user1");
        member.setEmail("test@example.com");

        repository.save(member);

        MemberRegisterRequest request = new MemberRegisterRequest();
        request.username = "タロウ";
        request.name = "岩手太郎";
        request.password = "password";
        request.email = "test@example.com";

        CommonResult result = service.register(request);

        System.out.println("登録成功：" + result.success);
        System.out.println("メッセージ：" + result.message);
    }
}