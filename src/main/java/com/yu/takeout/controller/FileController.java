package com.yu.takeout.controller;

import com.yu.takeout.common.ResultVo;
import com.yu.takeout.common.enums.CommonResponseEnum;
import com.yu.takeout.service.FileService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/file")
public class FileController {

    private final FileService fileService;

    @PostMapping("/upload")
    ResultVo<String> upload(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            log.error("上传文件为空！！!");
            return ResultVo.error(CommonResponseEnum.NO_FILE);
        }
        String url = fileService.upload(file);
        return ResultVo.success(url);
    }
}
