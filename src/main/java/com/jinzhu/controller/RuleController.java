package com.jinzhu.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.dao.RuleMapper;
import com.jinzhu.pojo.Rule;
import com.jinzhu.service.RuleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 权限规则控制器（与前端rule.js接口一一对应）
 */
@RestController
@RequestMapping("/api/admin/rule")
public class RuleController {

    private static final Logger log = LoggerFactory.getLogger(RuleController.class);

    @Autowired
    private RuleService ruleService;

    @Autowired
    private RuleMapper ruleMapper;

    /**
     * 分页查询规则列表
     * 前端接口：GET /api/admin/rule/{page}
     */
    @GetMapping("/{page}")
    public Map<String, Object> getRuleList(@PathVariable Integer page,
                                           @RequestParam(required = false) Map<String, Object> params) {
        Map<String, Object> result = new HashMap<>();

        try {
            if (page == null || page < 1) {
                page = 1;
            }

            // 构建查询条件
            LambdaQueryWrapper<Rule> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.orderByAsc(Rule::getOrder);

            // 查询所有规则
            List<Rule> allRules = ruleMapper.selectList(queryWrapper);

            // 构建树形结构
            List<Map<String, Object>> treeList = buildRuleTree(allRules);
            List<Map<String, Object>> flatList = buildFlatList(allRules);

            result.put("code", 200);
            result.put("message", "success");

            // 数据对象
            Map<String, Object> data = new HashMap<>();
            data.put("list", treeList);
            data.put("count", allRules.size());
            data.put("page", page);
            data.put("size", allRules.size());
            data.put("rules", flatList);

            result.put("data", data);

            // 直接将数据字段放在根级别，兼容前端
            result.put("list", treeList);
            result.put("count", allRules.size());
            result.put("page", page);
            result.put("size", allRules.size());
            result.put("rules", flatList);

        } catch (Exception e) {
            log.error("查询规则列表失败", e);
            result.put("code", 500);
            result.put("message", "查询失败：" + e.getMessage());

            Map<String, Object> data = new HashMap<>();
            data.put("list", new ArrayList<>());
            data.put("count", 0);
            data.put("page", page != null && page > 0 ? page : 1);
            data.put("size", 0);
            data.put("rules", new ArrayList<>());
            result.put("data", data);

            result.put("list", new ArrayList<>());
            result.put("count", 0);
            result.put("page", page != null && page > 0 ? page : 1);
            result.put("size", 0);
            result.put("rules", new ArrayList<>());
        }

        return result;
    }

    /**
     * 构建树形结构
     */
    private List<Map<String, Object>> buildRuleTree(List<Rule> allRules) {
        if (allRules == null || allRules.isEmpty()) {
            return new ArrayList<>();
        }

        // 先构建所有节点的Map
        Map<Long, Map<String, Object>> nodeMap = new HashMap<>();
        for (Rule rule : allRules) {
            nodeMap.put(rule.getId(), convertRuleToMap(rule));
        }

        // 构建树形结构
        List<Map<String, Object>> treeList = new ArrayList<>();
        for (Rule rule : allRules) {
            Map<String, Object> node = nodeMap.get(rule.getId());
            Long parentId = rule.getRuleId();

            if (parentId == null || parentId == 0) {
                // 根节点
                treeList.add(node);
            } else {
                // 子节点，添加到父节点的children中
                Map<String, Object> parentNode = nodeMap.get(parentId);
                if (parentNode != null) {
                    List<Map<String, Object>> children = (List<Map<String, Object>>) parentNode.get("child");
                    if (children == null) {
                        children = new ArrayList<>();
                        parentNode.put("child", children);
                    }
                    children.add(node);
                }
            }
        }

        return treeList;
    }

    /**
     * 构建扁平列表（用于cascader选择器）
     */
    private List<Map<String, Object>> buildFlatList(List<Rule> allRules) {
        if (allRules == null || allRules.isEmpty()) {
            return new ArrayList<>();
        }
        return allRules.stream()
                .map(this::convertRuleToMap)
                .collect(Collectors.toList());
    }

    /**
     * 将Rule转换为前端需要的Map格式
     */
    private Map<String, Object> convertRuleToMap(Rule rule) {
        Map<String, Object> map = new HashMap<>();
        map.put("id", rule.getId());
        map.put("name", rule.getName());
        map.put("rule_id", rule.getRuleId());
        map.put("menu", rule.getMenu());
        map.put("icon", rule.getIcon());
        map.put("frontpath", rule.getFrontpath());
        map.put("condition", rule.getCondition());
        map.put("method", rule.getMethod());
        map.put("status", rule.getStatus());
        map.put("order", rule.getOrder());
        map.put("child", new ArrayList<>());
        return map;
    }

    /**
     * 新增规则
     * 前端接口：POST /api/admin/rule
     */
    @PostMapping
    public Map<String, Object> createRule(@RequestBody Rule rule) {
        Map<String, Object> result = new HashMap<>();
        try {
            boolean success = ruleService.createRule(rule);
            result.put("code", success ? 200 : 500);
            result.put("message", success ? "创建成功" : "创建失败");
            result.put("success", success);
        } catch (Exception e) {
            log.error("创建规则失败", e);
            result.put("code", 500);
            result.put("message", "创建失败：" + e.getMessage());
            result.put("success", false);
        }
        return result;
    }

    /**
     * 修改规则
     * 前端接口：POST /api/admin/rule/{id}
     */
    @PostMapping("/{id}")
    public Map<String, Object> updateRule(@PathVariable Long id, @RequestBody Rule rule) {
        Map<String, Object> result = new HashMap<>();
        try {
            boolean success = ruleService.updateRule(id, rule);
            result.put("code", success ? 200 : 500);
            result.put("message", success ? "更新成功" : "更新失败");
            result.put("success", success);
        } catch (Exception e) {
            log.error("更新规则失败", e);
            result.put("code", 500);
            result.put("message", "更新失败：" + e.getMessage());
            result.put("success", false);
        }
        return result;
    }

    /**
     * 更新规则状态
     * 前端接口：POST /api/admin/rule/{id}/update_status
     */
    @PostMapping("/{id}/update_status")
    public Map<String, Object> updateRuleStatus(@PathVariable Long id, @RequestBody Map<String, Integer> params) {
        Map<String, Object> result = new HashMap<>();
        try {
            Integer status = params.get("status");
            boolean success = ruleService.updateRuleStatus(id, status);
            result.put("code", success ? 200 : 500);
            result.put("message", success ? "更新成功" : "更新失败");
            result.put("success", success);
        } catch (Exception e) {
            log.error("更新规则状态失败", e);
            result.put("code", 500);
            result.put("message", "更新失败：" + e.getMessage());
            result.put("success", false);
        }
        return result;
    }

    /**
     * 删除规则
     * 前端接口：POST /api/admin/rule/{id}/delete
     */
    @PostMapping("/{id}/delete")
    public Map<String, Object> deleteRule(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            boolean success = ruleService.deleteRule(id);
            result.put("code", success ? 200 : 500);
            result.put("message", success ? "删除成功" : "删除失败");
            result.put("success", success);
        } catch (Exception e) {
            log.error("删除规则失败", e);
            result.put("code", 500);
            result.put("message", "删除失败：" + e.getMessage());
            result.put("success", false);
        }
        return result;
    }
}
