package com.jinzhu.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jinzhu.pojo.Statistics1;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface Statistics1Mapper extends BaseMapper<Statistics1> {
    // 自定义查询：获取最新的基础统计数据
    Statistics1 selectLatestStatistics1();
}