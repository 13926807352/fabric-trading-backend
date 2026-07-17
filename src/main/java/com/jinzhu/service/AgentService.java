package com.jinzhu.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.jinzhu.pojo.Agent;
import java.util.Map;

public interface AgentService extends IService<Agent> {
    // 分页查询代理商列表
    IPage<Agent> getAgentList(Page<Agent> page, String query);
    // 获取代理商统计数据
    Map<String, Object> getAgentStatistics();
}