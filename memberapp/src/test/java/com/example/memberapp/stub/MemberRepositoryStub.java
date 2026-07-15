package com.example.memberapp.stub;

import java.util.ArrayList;
import java.util.List;

import com.example.memberapp.dto.MemberSearchCondition;
import com.example.memberapp.entity.Member;
import com.example.memberapp.repository.MemberRepository;

public class MemberRepositoryStub implements MemberRepository {

    // テスト用の会員一覧
    private List<Member> members = new ArrayList<>();

    

    @Override
    public Member findByUsername(String username) {
        
        for (Member member : members) {
            if (member.getUsername().equals(username)) {
                return member;
            }
        }
        return null;
    }

    @Override
    public Member findById(Long id) {
        for (Member member : members) {
            if (member.getMemberId().equals(id)) {
                return member;
            }
        }
        return null;
    }

    @Override
    public void save(Member member) {
        members.add(member);
    }

    @Override
    public void delete(Long id) {
        members.removeIf(member -> member.getMemberId().equals(id));
    }

    @Override
    public List<Member> search(MemberSearchCondition condition) {
        return members;
    }
}