package com.jinzhu.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jinzhu.pojo.SysConfig;
import org.apache.ibatis.annotations.Mapper;

/**
 * 系统配置Mapper接口（MyBatis-Plus）
 */
@Mapper
public interface SysConfigMapper extends BaseMapper<SysConfig> {
    // 基础CRUD由BaseMapper提供，如需自定义SQL可在此扩展
}