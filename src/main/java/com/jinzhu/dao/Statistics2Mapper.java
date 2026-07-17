package com.jinzhu.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jinzhu.pojo.Statistics2;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface Statistics2Mapper extends BaseMapper<Statistics2> {
    // 查询趋势统计数据（默认近30天）
    List<Statistics2> selectStatistics2List();
}