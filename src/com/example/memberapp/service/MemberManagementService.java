package com.example.memberapp.service;

import java.util.List;

import com.example.memberapp.dto.CommonResult;
import com.example.memberapp.dto.MemberSearchCondition;
import com.example.memberapp.dto.MemberUpdateRequest;
import com.example.memberapp.dto.MemberViewDTO;

public interface MemberManagementService {

    List<MemberViewDTO> search(MemberSearchCondition condition);

    MemberViewDTO getDetail(Long id);

    CommonResult update(MemberUpdateRequest request);

    CommonResult delete(Long id);
}