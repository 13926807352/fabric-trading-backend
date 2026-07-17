package com.jinzhu.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jinzhu.dao.DistributionSettingMapper;
import com.jinzhu.pojo.DistributionSetting;
import com.jinzhu.service.DistributionSettingService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class DistributionSettingServiceImpl extends ServiceImpl<DistributionSettingMapper, DistributionSetting>
        implements DistributionSettingService {

    @Resource
    private DistributionSettingMapper distributionSettingMapper;

    @Override
    public DistributionSetting getConfig() {
        // 分销配置默认只有一条记录，查询第一条
        QueryWrapper<DistributionSetting> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByDesc("create_time");
        queryWrapper.last("LIMIT 1");
        return distributionSettingMapper.selectOne(queryWrapper);
    }

    @Override
    public boolean setConfig(DistributionSetting setting) {
        if (setting.getId() == null) {
            // 新增配置
            return save(setting);
        } else {
            // 更新配置
            return updateById(setting);
        }
    }
}