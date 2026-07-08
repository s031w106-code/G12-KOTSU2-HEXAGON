package com.example.memberapp.service;

import java.util.List;

import com.example.memberapp.dto.CommonResult;
import com.example.memberapp.dto.InformationDTO;
import com.example.memberapp.dto.InformationRegisterRequest;
import com.example.memberapp.dto.InformationUpdateRequest;

public interface InformationManagementService {

    // 情報一覧を取得する
    List<InformationDTO> getList();

    // 情報詳細を取得する
    InformationDTO getDetail(Long id);

    // 情報を登録する
    CommonResult register(InformationRegisterRequest request);

    // 情報を更新する
    CommonResult update(InformationUpdateRequest request);

    // 情報を削除する
    CommonResult delete(Long id);
}