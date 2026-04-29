package com.example.springboot.entity;

public class ThreeModel {
    private Integer id;
    private String name;
    private String url;
    private String remark;
    private String uploadTime;

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getUrl() {
        return url;
    }

    public String getRemark() {
        return remark;
    }

    public String getUploadTime() {
        return uploadTime;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public void setUploadTime(String uploadTime) {
        this.uploadTime = uploadTime;
    }
}
