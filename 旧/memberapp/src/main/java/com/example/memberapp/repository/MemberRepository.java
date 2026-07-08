package com.example.memberapp.repository;

import com.example.memberapp.entity.Member;
import com.example.memberapp.dto.MemberSearchCondition;

import java.util.List;

public interface MemberRepository {

    // ユーザ名から会員情報を検索する
    Member findByUsername(String username);

    // IDから会員情報を検索する
    Member findById(Long id);

    // 会員情報を保存する
    void save(Member member);

    // 会員情報を削除する
    void delete(Long id);

    // 条件に一致する会員を検索する
    List<Member> search(MemberSearchCondition condition);
}