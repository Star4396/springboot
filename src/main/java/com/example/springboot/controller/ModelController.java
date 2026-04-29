package com.example.springboot.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.springboot.entity.Result;
import com.example.springboot.entity.ThreeModel;
import com.example.springboot.service.ModelService;
import com.github.pagehelper.PageInfo;

import cn.hutool.core.date.DateUtil;
import jakarta.annotation.Resource;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
@RequestMapping("/model")
public class ModelController {

    @Resource
    private ModelService modelService;

    @GetMapping("/selectAll")
    public Result getData(ThreeModel modelQuery,
        @RequestParam(defaultValue = "1") Integer currentPage,
        @RequestParam(defaultValue = "10") Integer pageSize
    ) {
        PageInfo<ThreeModel> modelData = modelService.getData(modelQuery, currentPage, pageSize);

        return Result.success(modelData);
    }

    @PostMapping("/add")
    public Result addData(@RequestBody ThreeModel threeModel) {
        threeModel.setUploadTime(DateUtil.now());
        threeModel.setName(threeModel.getUrl().substring(threeModel.getUrl().indexOf("_") + 1));
        modelService.addData(threeModel);
        
        return Result.success();
    }

    @PutMapping("/update")
    public Result updateData(@RequestBody ThreeModel threeModel) {
        threeModel.setUploadTime(DateUtil.now());
        threeModel.setName(threeModel.getUrl().substring(threeModel.getUrl().indexOf("_") + 1));
        modelService.updateData(threeModel);
        
        return Result.success();
    }

    @DeleteMapping("/deleteById/{id}")
    public Result deleteById(@PathVariable Integer id) {
        modelService.deleteById(id);

        return Result.success();
    }

    @DeleteMapping("/deleteBatch")
    public Result deleteBatch(@RequestBody List<Integer> list) {
        modelService.deleteBatch(list);

        return Result.success();
    }
    
}
