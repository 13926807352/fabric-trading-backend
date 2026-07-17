package com.jinzhu.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jinzhu.pojo.AgentStatistics;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.Map;

@Mapper
public interface AgentStatisticsMapper extends BaseMapper<AgentStatistics> {
    // 查询分销统计数据
    @Select("SELECT " +
            "SUM(total_order) AS totalOrder, " +
            "SUM(total_commission) AS totalCommission, " +
            "SUM(new_user) AS newUser " +
            "FROM agent_statistics")
    Map<String, Object> getAgentStatistics();
}