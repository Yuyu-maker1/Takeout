package com.yu.takeout.service;

import org.springframework.web.multipart.MultipartFile;

public interface FileService {

    /**
     * 单文件上传
     * @param file
     * @return
     */
    String upload(MultipartFile file);
}
