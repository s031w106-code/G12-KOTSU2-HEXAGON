package com.example.memberapp.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.example.memberapp.entity.Information;

public class InformationRepositoryImpl implements InformationRepository {

    private final Map<Long, Information> store = new HashMap<>();
    private long sequence = 1;

    @Override
    public List<Information> findAll() {
        // 登録されている情報を取得する
        return new ArrayList<>(store.values());
    }

    @Override
    public Information findById(Long id) {
        // IDに一致する情報を検索する
        return store.get(id);
    }

    @Override
    public void save(Information information) {

        // IDが未設定の場合は採番する
        if (information.getId() == null) {
            information.setId(sequence++);
        }

        // 情報を保存する
        store.put(information.getId(), information);
    }

    @Override
    public void delete(Long id) {

        // 情報を削除する
        store.remove(id);
    }

}