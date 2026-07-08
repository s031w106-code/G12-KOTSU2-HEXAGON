package com.example.memberapp.service;

import com.example.memberapp.dto.AuthResult;
import com.example.memberapp.entity.Member;
import com.example.memberapp.repository.MemberRepository;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private final MemberRepository memberRepository;

    public AuthServiceImpl(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    // ログイン認証を行う
    @Override
    public AuthResult authenticate(String username, String password) {

        // ユーザ名で会員情報を検索する
        Member member = memberRepository.findByUsername(username);

        // 会員が存在しない場合
        if(member == null){
            return new AuthResult(false, "ユーザ名が正しくありません", null);
        }

        // 入力されたパスワードをハッシュ化する
        String inputHash = hashPassword(password);

        // パスワードが一致しない場合
        if(!inputHash.equals(member.getPassword_hash())){
            return new AuthResult(false, "パスワードが正しくありません", null);
        }

        // ログイン成功
        return new AuthResult(true, "ログイン成功", null);
    }

    // パスワードをSHA-256でハッシュ化する
    private String hashPassword(String password){
        try{
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(password.getBytes(StandardCharsets.UTF_8));

            StringBuilder sb = new StringBuilder();
            for(byte b : bytes){
                sb.append(String.format("%02x", b));
            }
            return sb.toString();

        }catch(Exception e){
            throw new RuntimeException(e);
        }
    }
}
