package com.example.memberapp.dto;

import com.example.memberapp.enumtype.MemberStatus;
import com.example.memberapp.enumtype.Role;

// 会員情報を画面表示用に保持するDTO
public class MemberViewDTO {

    public Long memberId;
    public String name;
    public String email;
    public Role role;
    public MemberStatus status;

    public MemberViewDTO(Long memberId, String name, String email,
                         Role role, MemberStatus status) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.role = role;
        this.status = status;
    }
}