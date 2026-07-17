package com.jinzhu.controller;

import com.jinzhu.pojo.SysConfig;
import com.jinzhu.service.SysConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

/**
 * 系统配置控制器（对应前端sysconfig.js接口）
 */
@RestController
@RequestMapping("/api/admin/sysconfig")
public class SysConfigController {

    @Autowired
    private SysConfigService sysConfigService;

    /**
     * 获取系统配置（对应前端getSysconfig()）
     */
    @GetMapping
    public Map<String, Object> getSysconfig() {
        return sysConfigService.getSysConfig();
    }

    /**
     * 保存/更新系统配置（对应前端setSysconfig(data)）
     * 前端发送的是扁平化的配置对象，需要批量保存
     */
    @PostMapping
    public Boolean setSysconfig(@RequestBody Map<String, Object> configMap) {
        return sysConfigService.batchSaveSysConfig(configMap);
    }


    /**
     * 文件上传接口（对应前端uploadAction）
     */
    @PostMapping("/upload")
    public String uploadFile(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            throw new RuntimeException("上传文件不能为空");
        }
        // 实际业务需处理文件存储，此处模拟
        String fileName = file.getOriginalFilename();
        String fileType = fileName.substring(fileName.lastIndexOf(".") + 1);
        return sysConfigService.uploadFile(fileName, fileType);
    }
}