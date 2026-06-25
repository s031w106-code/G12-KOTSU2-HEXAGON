package com.example.memberapp.repository;

import com.example.memberapp.entity.Member;
import com.example.memberapp.dto.MemberSearchCondition;

import java.util.List;

public interface MemberRepository {

    Member findByUsername(String username);

    Member findById(Long id);

    void save(Member member);

    void delete(Long id);

    List<Member> search(MemberSearchCondition condition);
}