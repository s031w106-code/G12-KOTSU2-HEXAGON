package com.example.memberapp.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.example.memberapp.dto.CommonResult;
import com.example.memberapp.dto.InformationDTO;
import com.example.memberapp.dto.InformationRegisterRequest;
import com.example.memberapp.dto.InformationUpdateRequest;
import com.example.memberapp.entity.Information;
import com.example.memberapp.repository.InformationRepository;

public class InformationManagementServiceImpl implements InformationManagementService {

    private final InformationRepository repository;

    public InformationManagementServiceImpl(InformationRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<InformationDTO> getList() {

        // 情報一覧を取得する
        List<Information> list = repository.findAll();

        // DTOへ変換する
        List<InformationDTO> result = new ArrayList<>();

        for (Information information : list) {

            InformationDTO dto = new InformationDTO();
            dto.setId(information.getId());
            dto.setTitle(information.getTitle());
            dto.setContent(information.getContent());
            dto.setCreatedAt(information.getCreatedAt());
            dto.setUpdatedAt(information.getUpdatedAt());

            result.add(dto);
        }

        // 一覧を返す
        return result;
    }

    @Override
    public InformationDTO getDetail(Long id) {

        // IDから情報を取得する
        Information information = repository.findById(id);

        if (information == null) {
            return null;
        }

        // DTOへ変換する
        InformationDTO dto = new InformationDTO();
        dto.setId(information.getId());
        dto.setTitle(information.getTitle());
        dto.setContent(information.getContent());
        dto.setCreatedAt(information.getCreatedAt());
        dto.setUpdatedAt(information.getUpdatedAt());

        // 詳細情報を返す
        return dto;
    }

    @Override
    public CommonResult register(InformationRegisterRequest request) {

        // 登録する情報を作成する
        Information information = new Information();
        information.setTitle(request.getTitle());
        information.setContent(request.getContent());
        information.setCreatedAt(new Date());
        information.setUpdatedAt(new Date());

        // 情報を保存する
        repository.save(information);

        // 処理結果を作成する
        CommonResult result = new CommonResult(false, null);
        result.setSuccess(true);
        result.setMessage("登録しました。");

        return result;
    }

    @Override
    public CommonResult update(InformationUpdateRequest request) {

        // 更新対象の情報を取得する
        Information information = repository.findById(request.getId());

        CommonResult result = new CommonResult(false, null);

        // 情報が存在するか確認する
        if (information == null) {
            result.setSuccess(false);
            result.setMessage("情報が見つかりません。");
            return result;
        }

        // 情報を更新する
        information.setTitle(request.getTitle());
        information.setContent(request.getContent());
        information.setUpdatedAt(new Date());

        // 更新した情報を保存する
        repository.save(information);

        result.setSuccess(true);
        result.setMessage("更新しました。");

        return result;
    }

    @Override
    public CommonResult delete(Long id) {

        // 情報を削除する
        repository.delete(id);

        // 処理結果を作成する
        CommonResult result = new CommonResult(false, null);
        result.setSuccess(true);
        result.setMessage("削除しました。");

        return result;
    }
}