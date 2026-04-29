package com.example.springboot.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.springboot.entity.ThreeModel;
import com.example.springboot.mapper.ModelMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;

import jakarta.annotation.Resource;

@Service
public class ModelService {

    @Resource
    private ModelMapper modelMapper;

    public PageInfo<ThreeModel> getData(ThreeModel threeModel, Integer currentPage, Integer pageSize) {
        PageHelper.startPage(currentPage, pageSize);
        List<ThreeModel> modelData = modelMapper.findAll(threeModel);

        return PageInfo.of(modelData);
    }

    public void addData(ThreeModel threeModel) {
        modelMapper.addData(threeModel);
    }

    public void deleteById(Integer id) {
        modelMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> list) {
        for (Integer id: list) {
            this.deleteById(id);
        }
    }

    public void updateData(ThreeModel threeModel) {
        modelMapper.updateData(threeModel);
    }
}
