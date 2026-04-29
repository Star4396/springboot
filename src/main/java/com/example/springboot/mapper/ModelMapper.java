package com.example.springboot.mapper;

import java.util.List;

import com.example.springboot.entity.ThreeModel;

public interface ModelMapper {
    List<ThreeModel> findAll(ThreeModel threeModel);

    void deleteById(Integer id);

    void addData(ThreeModel threeModel);

    void updateData(ThreeModel threeModel);
}
