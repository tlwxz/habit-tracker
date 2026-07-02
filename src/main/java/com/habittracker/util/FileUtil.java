package com.habittracker.util;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

public class FileUtil {

    /** 项目静态资源目录前缀（开发阶段） */
    private static final String STATIC_DIR = "src/main/resources/static";

    /**
     * 保存上传文件并返回相对路径（/images/xxx/xxx.jpg）
     * @param subDir 子目录，如 "avatars"、"proofs"、"icons"
     * @param file   上传文件
     * @return 可直接存入 DB 的访问路径，如 /images/avatars/uuid.jpg
     */
    public static String save(String subDir, MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) {
            return null;
        }
        String original = file.getOriginalFilename();
        String suffix = original == null ? "" : original.substring(original.lastIndexOf('.'));
        String newName = UUID.randomUUID() + suffix;

        Path targetDir = Paths.get(STATIC_DIR, "images", subDir);
        Files.createDirectories(targetDir);

        Path targetFile = targetDir.resolve(newName);
        Files.write(targetFile, file.getBytes());

        return "/images/" + subDir + "/" + newName;
    }
}