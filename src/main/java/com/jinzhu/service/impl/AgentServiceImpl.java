package com.jinzhu.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jinzhu.dao.AgentMapper;
import com.jinzhu.dao.AgentStatisticsMapper;
import com.jinzhu.pojo.Agent;
import com.jinzhu.service.AgentService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Map;

@Service
public class AgentServiceImpl extends ServiceImpl<AgentMapper, Agent> implements AgentService {

    @Resource
    private AgentMapper agentMapper;
    @Resource
    private AgentStatisticsMapper agentStatisticsMapper;

    @Override
    public IPage<Agent> getAgentList(Page<Agent> page, String query) {
        return agentMapper.getAgentList(page, query);
    }

    @Override
    public Map<String, Object> getAgentStatistics() {
        return agentStatisticsMapper.getAgentStatistics();
    }
}