package com.example.memberapp.dto;

import com.example.memberapp.enumtype.MemberStatus;

// 会員更新情報を保持するDTO
public class MemberUpdateRequest {
    public Long memberId;
    public String email;
    public MemberStatus status;
}