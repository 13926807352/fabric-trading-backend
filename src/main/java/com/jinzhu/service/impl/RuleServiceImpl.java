package com.jinzhu.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.dao.RuleMapper;
import com.jinzhu.pojo.Rule;
import com.jinzhu.service.RuleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RuleServiceImpl implements RuleService {

    @Autowired
    private RuleMapper ruleMapper;

    @Override
    public List<Rule> getRuleList(Integer page) {
        Integer offset = (page - 1) * 10;
        return ruleMapper.selectRuleList(offset);
    }

    @Override
    public IPage<Rule> page(Page<Rule> pageParam, Object o) {
        return ruleMapper.selectPage(pageParam, null);
    }

    @Override
    public boolean createRule(Rule rule) {
        return ruleMapper.insertRule(rule) > 0;
    }

    @Override
    public boolean updateRule(Long id, Rule rule) {
        rule.setId(id);
        return ruleMapper.updateRule(rule) > 0;
    }

    @Override
    public boolean updateRuleStatus(Long id, Integer status) {
        return ruleMapper.updateRuleStatus(id, status) > 0;
    }

    @Override
    public boolean deleteRule(Long id) {
        return ruleMapper.deleteRule(id) > 0;
    }
}
