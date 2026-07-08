package com.example.memberapp.service;

import org.springframework.stereotype.Service;

import com.example.memberapp.dto.CommonResult;
import com.example.memberapp.dto.MemberRegisterRequest;
import com.example.memberapp.entity.Member;
import com.example.memberapp.enumtype.MemberStatus;
import com.example.memberapp.enumtype.Role;
import com.example.memberapp.repository.MemberRepository;

// 会員登録を行うサービス
@Service
public class MemberRegisterService {

    private final MemberRepository repository;

    public MemberRegisterService(MemberRepository repository) {
        this.repository = repository;
    }

    // 会員情報を登録する
    public CommonResult register(MemberRegisterRequest request) {

        CommonResult result = new CommonResult(false, null);

        // 同じユーザ名が存在するか確認する
        if (repository.findByUsername(request.getUsername()) != null) {
            result.setSuccess(false);
            result.setMessage("既に登録されています");
            return result;
        }

        // 会員情報を作成する
        Member member = new Member();
        member.setUsername(request.getUsername());
        member.setName(request.getName());
        member.setPassword_hash(request.getPassword());
        member.setEmail(request.getEmail());
        member.setRole(Role.MEMBER);
        member.setStatus(MemberStatus.ACTIVE);

        // 会員情報を保存する
        repository.save(member);

        result.setSuccess(true);
        result.setMessage("会員登録が完了しました");

        return result;
    }
}