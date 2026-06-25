package com.example.memberapp.service;

import com.example.memberapp.dto.CommonResult;
import com.example.memberapp.dto.MemberRegisterRequest;
import com.example.memberapp.entity.Member;
import com.example.memberapp.enumtype.MemberStatus;
import com.example.memberapp.enumtype.Role;
import com.example.memberapp.repository.MemberRepository;

public class MemberRegisterServiceImpl implements MemberRegisterService {

    private final MemberRepository repository;

    public MemberRegisterServiceImpl(MemberRepository repository) {
        this.repository = repository;
    }

    @Override
    public CommonResult register(MemberRegisterRequest request) {

        // ① ユーザ名重複チェック
        if (repository.findByUsername(request.username) != null) {
            return new CommonResult(false, "ユーザ名が既に使われています");
        }

        // ② メール重複チェック（任意だが実務的）
        for (Member m : repository.search(null)) {
            if (m.getEmail().equals(request.email)) {
                return new CommonResult(false, "メールアドレスが既に使われています");
            }
        }

        // ③ 会員作成
        Member member = new Member();
        member.setUsername(request.username);
        member.setName(request.name);

        // ※本当はハッシュ化するべき
        member.setPasswordHash(request.password);

        member.setEmail(request.email);
        member.setRole(Role.MEMBER);
        member.setStatus(MemberStatus.ACTIVE);

        // ④ 保存
        repository.save(member);

        return new CommonResult(true, "会員登録成功");
    }
}