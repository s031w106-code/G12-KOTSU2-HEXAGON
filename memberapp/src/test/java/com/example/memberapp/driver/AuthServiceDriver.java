package com.example.memberapp.driver;

import com.example.memberapp.dto.AuthResult;
import com.example.memberapp.repository.MemberRepository;
import com.example.memberapp.service.AuthServiceImpl;
import com.example.memberapp.stub.MemberRepositoryStub;

public class AuthServiceDriver {

    public static void main(String[] args) {

        MemberRepository repository = new MemberRepositoryStub();
        AuthServiceImpl service = new AuthServiceImpl(repository);

        // ユーザーが存在しない
        AuthResult result = service.authenticate("test", "password");
        System.out.println(result.success);
        System.out.println(result.message);
    }
}
