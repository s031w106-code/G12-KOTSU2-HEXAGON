package com.example.memberapp.repository;

import java.util.*;
import com.example.memberapp.entity.Member;
import com.example.memberapp.dto.MemberSearchCondition;
import org.springframework.stereotype.Repository;

@Repository
public class MemberRepositoryImpl implements MemberRepository {

    private final Map<Long, Member> store = new HashMap<>();
    private long sequence = 1;

    @Override
    public Member findByUsername(String username) {
        // ユーザ名が一致する会員を検索する
        for (Member m : store.values()) {
            // 一致する会員を返す
            if (m.getUsername().equals(username)) {
                return m;
            }
        }
        // 一致する会員が存在しない場合はnullを返す
        return null;
    }

    @Override
    public Member findById(Long id) {
        // IDに一致する会員を検索する
        return store.get(id);
    }

    @Override
    public void save(Member member) {
        // 会員IDが未設定の場合は採番する
        if (member.getMemberId() == null) {
            member.setMemberId(sequence++);
        }
        // 会員情報を保存する
        store.put(member.getMemberId(), member);
    }


    @Override
    public void delete(Long id) {
        // 会員情報を削除する
        store.remove(id);
    }

    @Override
    public List<Member> search(MemberSearchCondition condition) {
        // 登録されている会員情報を取得する
        return new ArrayList<>(store.values());
    }

    public MemberRepositoryImpl() {

    Member member = new Member();
    member.setMemberId(1L);
    member.setUsername("test");
    member.setName("テスト");
    member.setPasswordHash("1234");
    member.setEmail("test@test.com");

    store.put(member.getMemberId(), member);
}
}