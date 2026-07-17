package com.jinzhu.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jinzhu.pojo.DistributionSetting;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface DistributionSettingMapper extends BaseMapper<DistributionSetting> {
    // 基础CRUD由MyBatis-Plus BaseMapper提供，无需额外编写
}