package com.yu.takeout.service.impl;

import com.yu.takeout.service.FileService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class FileServiceImpl implements FileService {

//    private static final String FILE_PATH =
//        System.getProperty("user.dir") + "/src/main/resources/static/uploads";

    @Value("${file.upload-dir}")
    private String file_path;

    @Value("${file.base-url}")
    private String baseUrl;
//    private static final String FILE_PATH = "./files";
    @Override
    public String upload(MultipartFile file) {
        try {
            //1.确保上传目录存在
            File dir = new File(file_path);
            if (!dir.exists()) {
                dir.mkdirs();
            }
            // 2. 生成唯一文件名，防止覆盖和路径遍历攻击
            String originalFilename = file.getOriginalFilename();
            String suffix = originalFilename.substring(originalFilename.lastIndexOf("."));
            String newFileName = UUID.randomUUID().toString().
                    replace("-", "") + suffix;
            //3.文件路径
            Path filePath = Paths.get(file_path, newFileName);
            //4.写文件
            Files.copy(file.getInputStream(), filePath);
            // 5. 返回可访问的URL（files/实际项目中可能是 OSS 地址或 /{filename}）
            return baseUrl+newFileName;
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("文件上传失败"+ e.getMessage());
        }
    }
}
