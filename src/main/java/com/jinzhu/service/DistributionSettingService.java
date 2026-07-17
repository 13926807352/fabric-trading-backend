package com.jinzhu.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jinzhu.pojo.DistributionSetting;

public interface DistributionSettingService extends IService<DistributionSetting> {
    // 获取分销配置
    DistributionSetting getConfig();
    // 修改分销配置
    boolean setConfig(DistributionSetting setting);
}