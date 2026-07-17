package com.jinzhu.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jinzhu.pojo.Rule;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface RuleMapper extends BaseMapper<Rule> {
    /**
     * 分页查询规则列表
     * @param page 页码（前端传的page，需转换为limit偏移量：(page-1)*pageSize，此处假设pageSize=10）
     * @return 规则列表
     */
    List<Rule> selectRuleList(@Param("page") Integer page);

    /**
     * 新增规则
     * @param rule 规则实体
     * @return 影响行数
     */
    int insertRule(Rule rule);

    /**
     * 修改规则
     * @param rule 规则实体
     * @return 影响行数
     */
    int updateRule(Rule rule);

    /**
     * 更新规则状态
     * @param id 规则ID
     * @param status 状态
     * @return 影响行数
     */
    int updateRuleStatus(@Param("id") Long id, @Param("status") Integer status);

    /**
     * 删除规则（逻辑删除/物理删除，此处按前端接口做物理删除）
     * @param id 规则ID
     * @return 影响行数
     */
    int deleteRule(@Param("id") Long id);
}
