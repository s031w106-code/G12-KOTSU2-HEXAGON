package com.example.memberapp.service;

import com.example.memberapp.dto.AuthResult;
import com.example.memberapp.entity.Member;
import com.example.memberapp.repository.MemberRepository;
import com.example.memberapp.dto.MemberViewDTO;

public class AuthServiceImpl implements AuthService {

    private final MemberRepository repository;

    public AuthServiceImpl(MemberRepository repository) {
        this.repository = repository;
    }

    @Override
    public AuthResult authenticate(String username, String password) {

        Member member = repository.findByUsername(username);

        if (member == null) {
            return new AuthResult(false, "ユーザが存在しません", null);
        }

        if (!member.getPasswordHash().equals(password)) {
            return new AuthResult(false, "パスワードが違います", null);
        }

        MemberViewDTO dto = new MemberViewDTO(
                member.getMemberId(),
                member.getName(),
                member.getEmail(),
                member.getRole(),
                member.getStatus()
        );

        return new AuthResult(true, "ログイン成功", dto);
    }
}