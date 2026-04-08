package com.example.web.controller;
import com.example.web.annotation.ResponseResult;
import com.example.web.exception.CustomException;
import com.example.web.util.FileUtils;
import com.example.web.util.Mp4Utils;
import com.example.web.util.StringUtils;
import com.google.common.base.Strings;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.net.URLDecoder;
import java.util.*;

@Slf4j
@ResponseResult
@Api(tags = "文件上传√")
@RequestMapping("/file")
public class fileUploadController {


    @Value("${nginx.url}")
    public String nginxUrl ;

    @ResponseBody
    @ApiOperation("图片上传")
    @PostMapping("/uploadImage")
    public String uploadImage(@RequestPart MultipartFile file)  {
        Map<String,String> map = FileUtils.uploadFile(nginxUrl,file);
        return map.get("address");
    }


    @ResponseBody
    @ApiOperation("video上传,返回视频的地址和时间长度 秒单位")
    @PostMapping("/uploadvideo")
    public Map<String,String> uploadvideo(@RequestPart MultipartFile file){
    return FileUtils.uploadFile(nginxUrl,file);
    }



}
