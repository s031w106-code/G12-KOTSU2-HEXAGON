package com.example.memberapp.dto;

import com.example.memberapp.enumtype.MemberStatus;

// 会員検索条件を保持するDTO
public class MemberSearchCondition {
    public String name;
    public String email;
    public MemberStatus status;
}