package com.example.memberapp.repository;

import java.util.*;
import com.example.memberapp.entity.Member;
import com.example.memberapp.dto.MemberSearchCondition;

public class MemberRepositoryImpl implements MemberRepository {

    private final Map<Long, Member> store = new HashMap<>();
    private long sequence = 1;

    @Override
    public Member findByUsername(String username) {
        for (Member m : store.values()) {
            if (m.getUsername().equals(username)) {
                return m;
            }
        }
        return null;
    }

    @Override
    public Member findById(Long id) {
        return store.get(id);
    }

    @Override
    public void save(Member member) {
        if (member.getMemberId() == null) {
            member.setMemberId(sequence++);
        }
        store.put(member.getMemberId(), member);
    }

    @Override
    public void delete(Long id) {
        store.remove(id);
    }

    @Override
    public List<Member> search(MemberSearchCondition condition) {
        return new ArrayList<>(store.values());
    }
}