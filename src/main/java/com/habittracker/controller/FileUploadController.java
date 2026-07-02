package com.habittracker.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

@RestController
public class FileUploadController {

    private static final String UPLOAD_DIR = "src/main/resources/static/images/upload/";

    @PostMapping("/upload")
    public ResponseEntity<Map<String, Object>> upload(@RequestParam("file") MultipartFile file) {
        Map<String, Object> res = new HashMap<>();
        if (file.isEmpty()) {
            res.put("code", 1);
            res.put("msg", "文件为空");
            return ResponseEntity.ok(res);
        }
        try {
            String name = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Path path = Paths.get(UPLOAD_DIR + name);
            Files.createDirectories(path.getParent());
            Files.write(path, file.getBytes());
            res.put("code", 0);
            res.put("url", "/images/upload/" + name);
        } catch (IOException e) {
            res.put("code", 1);
            res.put("msg", "上传失败");
        }
        return ResponseEntity.ok(res);
    }
}