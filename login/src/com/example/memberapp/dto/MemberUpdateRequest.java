package com.example.memberapp.dto;

import com.example.memberapp.enumtype.MemberStatus;

public class MemberUpdateRequest {
    public Long memberId;
    public String email;
    public MemberStatus status;
}