package com.sky.controller.admin;

import com.sky.constant.MessageConstant;
import com.sky.result.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@RestController
@RequestMapping("/admin/common")
@Api
@Slf4j
public class CommonController {

    @PostMapping("upload")
    @ApiOperation("upload file")
    public Result<String> upload(MultipartFile file) {
        log.info("upload file:{}", file);
        try {
            String originalFilename = file.getOriginalFilename();
            String ext = originalFilename.substring(originalFilename.lastIndexOf("."));
            String fileName = UUID.randomUUID().toString() + ext;
            file.transferTo(new File("E/files" + fileName));
            return Result.success(fileName);
        } catch (IOException e) {
            // throw new RuntimeException(e);
            log.error("文件上传失败");
        }
        return Result.error(MessageConstant.UNKNOWN_ERROR);
    }
}
