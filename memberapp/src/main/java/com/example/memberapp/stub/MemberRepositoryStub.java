package com.example.memberapp.stub;

import java.util.List;
import java.util.ArrayList;

import com.example.memberapp.dto.MemberSearchCondition;
import com.example.memberapp.entity.Member;
import com.example.memberapp.enumtype.MemberStatus;
import com.example.memberapp.enumtype.Role;
import com.example.memberapp.repository.MemberRepository;

public class MemberRepositoryStub implements MemberRepository {

    @Override
    public Member findByUsername(String username) {

        if ("user".equals(username)) {
            Member member = new Member();
            member.setMemberId(1L);
            member.setUsername("user");
            member.setPasswordHash("password");
            member.setName("テストユーザー");
            member.setEmail("test@example.com");
            member.setRole(Role.MEMBER);
            member.setStatus(MemberStatus.ACTIVE);

            return member;
        }

        return null;
    }

    @Override
    public Member findById(Long id) {
        return null;
    }

    @Override
    public void save(Member member) {
    }

    @Override
    public void delete(Long id) {
       
    }

    @Override
    public List<Member> search(MemberSearchCondition condition) {
        return new ArrayList();
    }

}
