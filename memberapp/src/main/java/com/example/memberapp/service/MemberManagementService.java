package com.example.memberapp.service;

import java.util.List;

import com.example.memberapp.dto.CommonResult;
import com.example.memberapp.dto.MemberSearchCondition;
import com.example.memberapp.dto.MemberUpdateRequest;
import com.example.memberapp.dto.MemberViewDTO;

public interface MemberManagementService {

    // 会員を検索する
    List<MemberViewDTO> search(MemberSearchCondition condition);

    // 会員情報を取得する
    MemberViewDTO getDetail(Long id);

    // 会員情報を更新する
    CommonResult update(MemberUpdateRequest request);

    // 会員情報を削除する
    CommonResult delete(Long id);
}