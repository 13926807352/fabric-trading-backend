package com.jinzhu.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.pojo.Rule;

import java.util.List;

public interface RuleService {
    /**
     * 分页查询规则列表
     * @param page 页码
     * @return 规则列表
     */
    List<Rule> getRuleList(Integer page);

    /**
     * 新增规则
     * @param rule 规则实体
     * @return 新增结果
     */
    boolean createRule(Rule rule);

    /**
     * 修改规则
     * @param id 规则ID
     * @param rule 规则实体
     * @return 修改结果
     */
    boolean updateRule(Long id, Rule rule);

    /**
     * 更新规则状态
     * @param id 规则ID
     * @param status 状态
     * @return 更新结果
     */
    boolean updateRuleStatus(Long id, Integer status);

    /**
     * 删除规则
     * @param id 规则ID
     * @return 删除结果
     */
    boolean deleteRule(Long id);

    IPage<Rule> page(Page<Rule> pageParam, Object o);
}