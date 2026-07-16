package com.example.memberapp.service;

import org.springframework.stereotype.Service;

import com.example.memberapp.dto.CommonResult;
import com.example.memberapp.dto.MemberRegisterRequest;
import com.example.memberapp.entity.Member;
import com.example.memberapp.enumtype.MemberStatus;
import com.example.memberapp.enumtype.Role;
import com.example.memberapp.repository.MemberRepository;

@Service
public class MemberRegisterServiceImpl implements MemberRegisterService {

    private final MemberRepository repository;

    public MemberRegisterServiceImpl(MemberRepository repository) {
        this.repository = repository;
    }

    @Override
    public CommonResult register(MemberRegisterRequest request) {

        // ユーザー名未入力チェック
        if (request.username == null || request.username.isBlank()) {
            return new CommonResult(false, "ユーザー名を入力してください");
        }

        // ユーザ名重複チェック
        if (repository.findByUsername(request.username) != null) {
            return new CommonResult(false, "ユーザ名が既に使われています");
        }

        // メール重複チェック
        for (Member m : repository.search(null)) {
            if (m.getEmail().equals(request.email)) {
                return new CommonResult(false, "メールアドレスが既に使われています");
            }
        }

        // 会員作成
        Member member = new Member();
        member.setUsername(request.username);
        member.setName(request.name);
        member.setPasswordHash(request.password);
        member.setEmail(request.email);

        member.setRole(Role.MEMBER);
        member.setStatus(MemberStatus.ACTIVE);

        repository.save(member);

        return new CommonResult(true, "会員登録成功");
    }
}