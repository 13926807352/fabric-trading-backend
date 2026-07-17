package com.jinzhu.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jinzhu.pojo.SysConfig;

import java.util.Map;

/**
 * 系统配置Service接口
 */
public interface SysConfigService extends IService<SysConfig> {
    /**
     * 获取所有系统配置（转Map）
     */
    Map<String, Object> getSysConfig();

    /**
     * 批量保存系统配置
     * @param configMap 前端发送的配置数据
     */
    boolean batchSaveSysConfig(Map<String, Object> configMap);

    /**
     * 保存/更新系统配置（单个）
     */
    boolean saveSysConfig(SysConfig sysConfig);

    /**
     * 处理文件上传，返回存储路径
     */
    String uploadFile(String filePath, String fileType);
}
