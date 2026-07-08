package com.example.memberapp.repository;

import java.util.List;

import com.example.memberapp.entity.Information;

public interface InformationRepository {

    // 全ての情報を取得する
    List<Information> findAll();

    // IDから情報を検索する
    Information findById(Long id);

    // 情報を保存する
    void save(Information information);

    // 情報を削除する
    void delete(Long id);
}