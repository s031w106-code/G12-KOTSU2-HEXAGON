package com.example.memberapp.driver;

import com.example.memberapp.dto.AuthResult;
import com.example.memberapp.entity.Member;
import com.example.memberapp.repository.MemberRepository;
import com.example.memberapp.service.AuthServiceImpl;
import com.example.memberapp.stub.MemberRepositoryStub;

public class AuthServiceDriver {

    public static void main(String[] args) {

        MemberRepository repository = new MemberRepositoryStub();
        AuthServiceImpl service = new AuthServiceImpl(repository);

        // テストデータを登録
        Member member = new Member();
        member.setMemberId(1L);
        member.setUsername("tanaka");
        member.setPasswordHash("password");

        repository.save(member);

        // ログイン
        AuthResult result = service.authenticate("", "");

        System.out.println(result.success);
        System.out.println(result.message);
    }
}
