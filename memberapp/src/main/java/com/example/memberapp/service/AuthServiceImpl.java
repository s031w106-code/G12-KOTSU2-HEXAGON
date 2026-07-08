package com.example.memberapp.service;

import com.example.memberapp.dto.AuthResult;
import com.example.memberapp.entity.Member;
import com.example.memberapp.repository.MemberRepository;
import com.example.memberapp.dto.MemberViewDTO;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private final MemberRepository repository;

    public AuthServiceImpl(MemberRepository repository) {
        this.repository = repository;
    }

    @Override
    public AuthResult authenticate(String username, String password) {

        // ユーザ名から会員情報を取得する
        Member member = repository.findByUsername(username);

        // 会員が存在するか確認する
        if (member == null) {
            return new AuthResult(false, "ユーザが存在しません", null);
        }

        // パスワードが一致するか確認する
        if (!member.getPassword_hash().equals(password)) {
            return new AuthResult(false, "パスワードが違います", null);
        }

        // 会員情報をDTOへ変換する
        MemberViewDTO dto = new MemberViewDTO(
                member.getMember_id(),
                member.getName(),
                member.getEmail(),
                member.getRole(),
                member.getStatus()
        );

        // 認証結果を返す
        return new AuthResult(true, "ログイン成功", dto);
    }
}