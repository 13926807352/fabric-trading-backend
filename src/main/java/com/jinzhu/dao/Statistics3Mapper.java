package com.jinzhu.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jinzhu.pojo.Statistics3;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface Statistics3Mapper extends BaseMapper<Statistics3> {
    // 根据类型查询维度统计数据
    List<Statistics3> selectStatistics3ByType(@Param("type") String type);
}