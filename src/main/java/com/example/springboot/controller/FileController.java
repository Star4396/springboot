package com.example.springboot.controller;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.springboot.entity.Result;
import com.example.springboot.exception.CustomException;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@RequestMapping("/files")
public class FileController {

    @Value("${file.upload.path}")
    private String uploadPath;

    @Value("${file.download.prefix}")
    private String downloadPrefix;

    @PostMapping("/upload")
    public Result upload(MultipartFile file) {
        // 判断文件是否为空
        if (file.isEmpty()) {
            throw new CustomException(500, "上传文件为空！");
        }

        // 检查存储路径是否存在
        Path dirPath = Paths.get(uploadPath);
        try {
            if (!Files.isDirectory(dirPath)) {
                Files.createDirectories(dirPath);
            }
        } catch (Exception e) {
            throw new CustomException(500, "目录创建失败：" + e.getMessage());
        }

        // 赋予一个唯一的文件名称
        String originalFileName = file.getOriginalFilename();
        String fileName = UUID.randomUUID().toString()+ "_" + originalFileName;

        // 获取写入地址
        Path targetPath = Paths.get(uploadPath, fileName);

        // 以流的方式写入文件
        try (InputStream inputStream = file.getInputStream()) {
            Files.copy(inputStream, targetPath, StandardCopyOption.REPLACE_EXISTING);
        } catch (Exception e) {
            throw new CustomException(500, "文件写入失败：" + e.getMessage());
        }

        String downloadPath = downloadPrefix + fileName;
        
        return Result.success(downloadPath);
    }

    @GetMapping("/download/{fileName}")
    public ResponseEntity<InputStreamResource> download(@PathVariable String fileName) {
        Path targetPath = Paths.get(uploadPath, fileName);

        if (!Files.exists(targetPath)) {
            throw new CustomException(404, "文件不存在！" + fileName);
        }

        try {
            HttpHeaders headers = new HttpHeaders();
            String originalFileName = fileName.substring(fileName.indexOf("_") + 1);
            headers.add("Content-Disposition", "attachment; filename=\"" + 
                    new String(originalFileName.getBytes("UTF-8"), "ISO-8859-1") + "\"");

            // 添加的CORS头
            headers.add("Access-Control-Allow-Origin", "*");
            headers.add("Access-Control-Allow-Methods", "GET");
            headers.add("Access-Control-Expose-Headers", "Content-Length, Content-Type");

            MediaType mediaType;
            if (originalFileName.endsWith(".glb")) {
                mediaType = MediaType.parseMediaType("model/gltf-binary");
            } else {
                mediaType = MediaType.APPLICATION_OCTET_STREAM;
            }

            InputStream inputStream = Files.newInputStream(targetPath);
            InputStreamResource resource = new InputStreamResource(inputStream);

            return ResponseEntity.ok()
                        .headers(headers)
                        .contentType(mediaType)
                        .body(resource);

        } catch (Exception e) {
            throw new CustomException(500, "文件下载失败：" + e.getMessage());
        }
    }
    
    
}
