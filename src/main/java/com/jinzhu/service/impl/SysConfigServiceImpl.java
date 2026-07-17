package com.jinzhu.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jinzhu.dao.SysConfigMapper;
import com.jinzhu.pojo.SysConfig;
import com.jinzhu.service.SysConfigService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 系统配置Service实现类
 */
@Service
public class SysConfigServiceImpl extends ServiceImpl<SysConfigMapper, SysConfig> implements SysConfigService {

    private final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * 获取所有系统配置（转Map）
     */
    @Override
public Map<String, Object> getSysConfig() {
    List<SysConfig> sysConfigList = this.list();
    Map<String, String> configMap = new HashMap<>();
    for (SysConfig config : sysConfigList) {
        configMap.put(config.getConfigKey(), config.getConfigValue());
    }

    Map<String, Object> result = new HashMap<>();

    // 1. 基础配置
    result.put("open_reg", parseSafeInt(configMap.getOrDefault("open_reg", "1"), 1));
    result.put("reg_method", configMap.getOrDefault("reg_method", "username"));
    result.put("password_min", parseSafeInt(configMap.getOrDefault("password_min", "7"), 7));

    // 2. 【核心修复】确保 password_encrypt 永远不为 null
    // 如果数据库是 null，这里会返回 ""。前端拿到 "" 执行 split 会得到 [""]，不会报错。
    String pwdEncrypt = configMap.get("password_encrypt");
    result.put("password_encrypt", pwdEncrypt == null ? "" : pwdEncrypt);

    result.put("upload_method", configMap.getOrDefault("upload_method", "oss"));

    // 3. upload_config 处理
    String uploadConfigJson = configMap.getOrDefault("upload_config", "{}");
    try {
        Map<String, String> uploadConfig = objectMapper.readValue(uploadConfigJson, Map.class);
        result.put("upload_config", uploadConfig);
    } catch (Exception e) {
        Map<String, String> defaultUploadConfig = new HashMap<>();
        defaultUploadConfig.put("Bucket", "");
        defaultUploadConfig.put("ACCESS_KEY", "");
        defaultUploadConfig.put("SECRET_KEY", "");
        defaultUploadConfig.put("http", "");
        result.put("upload_config", defaultUploadConfig);
    }

    result.put("api_safe", parseSafeInt(configMap.getOrDefault("api_safe", "1"), 1));
    result.put("api_secret", configMap.getOrDefault("api_secret", ""));

    // 4. 购物设置
    result.put("close_order_minute", parseSafeInt(configMap.getOrDefault("close_order_minute", "30"), 30));
    result.put("auto_received_day", parseSafeInt(configMap.getOrDefault("auto_received_day", "7"), 7));
    result.put("after_sale_day", parseSafeInt(configMap.getOrDefault("after_sale_day", "7"), 7));

    // 5. 支付宝配置
    String alipayJson = configMap.getOrDefault("alipay", "{}");
    try {
        Map<String, String> alipayConfig = objectMapper.readValue(alipayJson, Map.class);
        result.put("alipay", alipayConfig);
    } catch (Exception e) {
        Map<String, String> defaultAlipay = new HashMap<>();
        defaultAlipay.put("app_id", "");
        defaultAlipay.put("ali_public_key", "");
        defaultAlipay.put("private_key", "");
        result.put("alipay", defaultAlipay);
    }

    // 6. 微信支付配置
    String wxpayJson = configMap.getOrDefault("wxpay", "{}");
    try {
        Map<String, String> wxpayConfig = objectMapper.readValue(wxpayJson, Map.class);
        result.put("wxpay", wxpayConfig);
    } catch (Exception e) {
        Map<String, String> defaultWxpay = new HashMap<>();
        defaultWxpay.put("app_id", "");
        defaultWxpay.put("miniapp_id", "");
        defaultWxpay.put("secret", "");
        defaultWxpay.put("appid", "");
        defaultWxpay.put("mch_id", "");
        defaultWxpay.put("key", "");
        defaultWxpay.put("cert_client", "");
        defaultWxpay.put("cert_key", "");
        result.put("wxpay", defaultWxpay);
    }

    return result;
}


    @Override
    public boolean batchSaveSysConfig(Map<String, Object> configMap) {
        try {
            for (Map.Entry<String, Object> entry : configMap.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();

                if (!validateConfigValue(key, value)) {
                    continue;
                }

                // 👇 新增：处理前端传来的 password_encrypt 数组
                // 前端传过来的是数组 ["", "0", "1"]，需转为字符串 ",0,1" 存库
                if ("password_encrypt".equals(key)) {
                    if (value instanceof List) {
                        value = String.join(",", (List<String>) value);
                    } else if (value instanceof String[]) {
                        value = String.join(",", (String[]) value);
                    }
                }

                // 处理 upload_config
                if ("upload_config".equals(key)) {
                    try {
                        value = objectMapper.writeValueAsString(value);
                    } catch (Exception e) {
                        value = "{}";
                    }
                }

                // 处理 alipay 和 wxpay
                if ("alipay".equals(key) || "wxpay".equals(key)) {
                    try {
                        value = objectMapper.writeValueAsString(value);
                    } catch (Exception e) {
                        value = "{}";
                    }
                }

                String valueStr = value != null ? value.toString() : "";

                SysConfig existConfig = this.lambdaQuery()
                        .eq(SysConfig::getConfigKey, key)
                        .one();

                if (existConfig != null) {
                    existConfig.setConfigValue(valueStr);
                    existConfig.setUpdateTime(LocalDateTime.now());
                    this.updateById(existConfig);
                } else {
                    SysConfig newConfig = new SysConfig();
                    newConfig.setConfigKey(key);
                    newConfig.setConfigValue(valueStr);
                    newConfig.setCreateTime(LocalDateTime.now());
                    newConfig.setUpdateTime(LocalDateTime.now());
                    this.save(newConfig);
                }
            }
            return true;
        } catch (Exception e) {
            throw new RuntimeException("保存系统配置失败：" + e.getMessage());
        }
    }


    /**
     * 安全解析整数，转换失败则返回默认值
     */
    private int parseSafeInt(String val, int defaultVal) {
        try {
            return Integer.parseInt(val);
        } catch (NumberFormatException e) {
            return defaultVal;
        }
    }

    /**
     * 校验配置值的合法性
     * 防止前端表单绑定错误导致的数据污染
     */
    private boolean validateConfigValue(String key, Object value) {
        if (value == null) {
            return false;
        }

        String valueStr = value.toString();

        // open_reg 和 api_safe 只能接受 0 或 1
        if ("open_reg".equals(key) || "api_safe".equals(key)) {
            try {
                int val = Integer.parseInt(valueStr);
                if (val != 0 && val != 1) {
                    return false;
                }
            } catch (NumberFormatException e) {
                return false;
            }
        }

        // password_min 必须是正整数
        if ("password_min".equals(key)) {
            try {
                int val = Integer.parseInt(valueStr);
                if (val <= 0) {
                    return false;
                }
            } catch (NumberFormatException e) {
                return false;
            }
        }

        // reg_method 只能是 username 或 phone
        if ("reg_method".equals(key)) {
            if (!"username".equals(valueStr) && !"phone".equals(valueStr)) {
                return false;
            }
        }

        // upload_method 只能是 oss 或其他合法值
        if ("upload_method".equals(key)) {
            if (valueStr.isEmpty()) {
                return false;
            }
        }

        return true;
    }

    /**
     * 保存/更新系统配置（单个）
     */
    @Override
    public boolean saveSysConfig(SysConfig sysConfig) {
        if (sysConfig.getId() == null) {
            SysConfig existConfig = this.lambdaQuery()
                    .eq(SysConfig::getConfigKey, sysConfig.getConfigKey())
                    .one();
            if (existConfig != null) {
                throw new RuntimeException("配置键已存在：" + sysConfig.getConfigKey());
            }
            return this.save(sysConfig);
        } else {
            return this.updateById(sysConfig);
        }
    }

    /**
     * 处理文件上传，返回存储路径
     */
    @Override
    public String uploadFile(String filePath, String fileType) {
        if (!StringUtils.hasText(filePath) || !StringUtils.hasText(fileType)) {
            throw new RuntimeException("文件路径/类型不能为空");
        }
        // 实际业务中需对接文件存储（如本地/OSS），此处模拟返回路径
        String uploadUrl = "/upload/sysconfig/" + System.currentTimeMillis() + "_" + filePath;
        // 可将上传路径存入系统配置
        SysConfig uploadConfig = new SysConfig();
        uploadConfig.setConfigKey("upload_base_path");
        uploadConfig.setConfigValue(uploadUrl);
        uploadConfig.setConfigDesc("系统配置文件上传基础路径");
        uploadConfig.setUploadType(fileType);
        this.saveSysConfig(uploadConfig);
        return uploadUrl;
    }
}