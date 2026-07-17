package com.jinzhu.controller;

import com.jinzhu.dao.RuleMapper;
import com.jinzhu.pojo.Manager;
import com.jinzhu.pojo.Rule;
import com.jinzhu.service.ManagerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin")
public class ManagerController {

    private static final Logger log = LoggerFactory.getLogger(ManagerController.class);

    @Autowired
    private ManagerService managerService;

    @Autowired
    private RuleMapper ruleMapper;

    // 登录
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> params) {
        Map<String, Object> result = new HashMap<>();
        try {
            String username = params.get("username");
            String password = params.get("password");

            Map<String, Object> loginResult = managerService.login(username, password);

            result.put("code", 200);
            result.put("message", "登录成功");
            result.put("data", loginResult);
            result.put("token", loginResult.get("token"));
        } catch (Exception e) {
            log.error("登录失败", e);
            result.put("code", 500);
            result.put("message", e.getMessage());
        }
        return result;
    }

        // 获取用户信息 & 菜单（从数据库动态获取）
    @PostMapping("/getinfo")
    public Map<String, Object> getinfo(@RequestHeader(value = "token", required = false) String token) {
        log.info("=== /getinfo 接口被调用 ===");
        log.info("Token: {}", token);

        Map<String, Object> userInfo = new HashMap<>();
        userInfo.put("id", 1);
        userInfo.put("username", "admin");
        userInfo.put("avatar", "https://via.placeholder.com/100");
        userInfo.put("role", "admin");

        List<Rule> allRules = ruleMapper.selectList(
            new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<Rule>()
                .orderByAsc(Rule::getOrder)
        );
        List<Map<String, Object>> menus = buildMenuTree(allRules);

        log.info("返回菜单数量: {}", menus.size());
        log.info("菜单数据: {}", menus);

        // 修复：从数据库规则表中收集所有权限标识
        List<String> ruleNames = allRules.stream()
                .filter(rule -> rule.getName() != null && !rule.getName().isEmpty())
                .map(Rule::getName)
                .collect(Collectors.toList());

        // 添加统计接口的权限标识
        ruleNames.add("getStatistics1,GET");
        ruleNames.add("getStatistics2,GET");
        ruleNames.add("getStatistics3,GET");

        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "获取用户信息成功");

        result.put("user", userInfo);
        result.put("menus", menus);
        result.put("ruleNames", ruleNames);

        return result;
    }

    /**
     * 构建菜单树形结构
     */
    private List<Map<String, Object>> buildMenuTree(List<Rule> allRules) {
        if (allRules == null || allRules.isEmpty()) {
            return new ArrayList<>();
        }

        // 只返回菜单类型（menu=1）且启用状态（status=1）的规则
        List<Rule> menuRules = allRules.stream()
                .filter(rule -> rule.getMenu() != null && rule.getMenu() == 1)
                .filter(rule -> rule.getStatus() != null && rule.getStatus() == 1)
                .collect(Collectors.toList());

        // 构建树形结构
        Map<Long, Map<String, Object>> nodeMap = new HashMap<>();
        for (Rule rule : menuRules) {
            nodeMap.put(rule.getId(), convertRuleToMenuMap(rule));
        }

        List<Map<String, Object>> treeList = new ArrayList<>();
        for (Rule rule : menuRules) {
            Map<String, Object> node = nodeMap.get(rule.getId());
            Long parentId = rule.getRuleId();

            if (parentId == null || parentId == 0) {
                treeList.add(node);
            } else {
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
     * 将Rule转换为菜单Map格式
     */
    private Map<String, Object> convertRuleToMenuMap(Rule rule) {
        Map<String, Object> map = new HashMap<>();
        map.put("id", rule.getId());
        map.put("name", rule.getName());
        map.put("frontpath", rule.getFrontpath());
        map.put("icon", rule.getIcon());
        map.put("child", new ArrayList<>());
        return map;
    }


    /**
     * 获取管理员列表
     * 前端接口：getManagerList(page, query) → GET /api/admin/manager/{page}?keyword=xxx
     */
    @GetMapping("/manager/{page}")
    public Map<String, Object> getManagerList(
            @PathVariable Integer page,
            @RequestParam(required = false) String keyword) {

        Map<String, Object> result = new HashMap<>();

        try {
            if (page == null || page < 1) {
                page = 1;
            }

            Map<String, Object> query = new HashMap<>();
            if (keyword != null && !keyword.trim().isEmpty()) {
                query.put("keyword", keyword);
            }

            Map<String, Object> managerListResult = managerService.getManagerList(page, query);

            result.put("code", 200);
            result.put("message", "success");

            Map<String, Object> data = new HashMap<>();
            data.put("list", managerListResult.get("list"));
            data.put("count", managerListResult.get("total"));
            data.put("page", managerListResult.get("page"));
            data.put("size", managerListResult.get("size"));

            result.put("data", data);

            result.put("list", managerListResult.get("list"));
            result.put("count", managerListResult.get("total"));
            result.put("page", managerListResult.get("page"));
            result.put("size", managerListResult.get("size"));

        } catch (Exception e) {
            log.error("查询管理员列表失败", e);
            result.put("code", 500);
            result.put("message", "查询失败：" + e.getMessage());

            Map<String, Object> data = new HashMap<>();
            data.put("list", new ArrayList<>());
            data.put("count", 0);
            data.put("page", page != null && page > 0 ? page : 1);
            data.put("size", 10);
            result.put("data", data);

            result.put("list", new ArrayList<>());
            result.put("count", 0);
            result.put("page", page != null && page > 0 ? page : 1);
            result.put("size", 10);
        }

        return result;
    }

    /**
     * 更新管理员状态
     * 前端接口：updateManagerStatus(id, status) → POST /api/admin/manager/{id}/update_status
     */
    @PostMapping("/manager/{id}/update_status")
    public Map<String, Object> updateManagerStatus(
            @PathVariable Long id,
            @RequestBody Map<String, Integer> params) {

        Map<String, Object> result = new HashMap<>();
        try {
            Integer status = params.get("status");
            managerService.updateManagerStatus(id, status);

            result.put("code", 200);
            result.put("message", "更新成功");
            result.put("success", true);
        } catch (Exception e) {
            log.error("更新管理员状态失败", e);
            result.put("code", 500);
            result.put("message", "更新失败：" + e.getMessage());
            result.put("success", false);
        }
        return result;
    }

    /**
     * 创建管理员
     * 前端接口：createManager(data) → POST /api/admin/manager
     */
    @PostMapping("/manager")
    public Map<String, Object> createManager(@RequestBody Manager manager) {
        Map<String, Object> result = new HashMap<>();
        try {
            managerService.createManager(manager);

            result.put("code", 200);
            result.put("message", "创建成功");
            result.put("success", true);
        } catch (Exception e) {
            log.error("创建管理员失败", e);
            result.put("code", 500);
            result.put("message", "创建失败：" + e.getMessage());
            result.put("success", false);
        }
        return result;
    }

    /**
     * 修改管理员信息
     * 前端接口：updateManager(id, data) → POST /api/admin/manager/{id}
     */
    @PostMapping("/manager/{id}")
    public Map<String, Object> updateManager(
            @PathVariable Long id,
            @RequestBody Manager manager) {

        Map<String, Object> result = new HashMap<>();
        try {
            managerService.updateManager(id, manager);

            result.put("code", 200);
            result.put("message", "更新成功");
            result.put("success", true);
        } catch (Exception e) {
            log.error("更新管理员信息失败", e);
            result.put("code", 500);
            result.put("message", "更新失败：" + e.getMessage());
            result.put("success", false);
        }
        return result;
    }

    /**
     * 删除管理员
     * 前端接口：deleteManager(id) → POST /api/admin/manager/{id}/delete
     */
    @PostMapping("/manager/{id}/delete")
    public Map<String, Object> deleteManager(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            managerService.deleteManager(id);

            result.put("code", 200);
            result.put("message", "删除成功");
            result.put("success", true);
        } catch (Exception e) {
            log.error("删除管理员失败", e);
            result.put("code", 500);
            result.put("message", "删除失败：" + e.getMessage());
            result.put("success", false);
        }
        return result;
    }

    /**
     * 修改密码
     * 前端接口：updatepassword(data) → POST /api/admin/updatepassword
     */
    @PostMapping("/updatepassword")
    public Map<String, Object> updatePassword(@RequestBody Map<String, String> params) {
        Map<String, Object> result = new HashMap<>();
        try {
            managerService.updatePassword(params);

            result.put("code", 200);
            result.put("message", "密码修改成功");
            result.put("success", true);
        } catch (Exception e) {
            log.error("修改密码失败", e);
            result.put("code", 500);
            result.put("message", "修改失败：" + e.getMessage());
            result.put("success", false);
        }
        return result;
    }

    /**
     * 退出登录
     * 前端接口：logout() → POST /api/admin/logout
     */
    @PostMapping("/logout")
    public Map<String, Object> logout(@RequestHeader(value = "token", required = false) String token) {
        Map<String, Object> result = new HashMap<>();
        try {
            managerService.logout(token);

            result.put("code", 200);
            result.put("message", "退出成功");
        } catch (Exception e) {
            log.error("退出登录失败", e);
            result.put("code", 500);
            result.put("message", "退出失败：" + e.getMessage());
        }
        return result;
    }

//    // 工具方法
//    private Map<String, Object> makeMenu(int id, String menuName, String frontpath, String icon, List<Map<String, Object>> child) {
//        Map<String, Object> map = new HashMap<>();
//        map.put("id", id);
//        map.put("menuName", menuName);
//        map.put("frontpath", frontpath);
//        map.put("icon", icon);
//        map.put("child", child == null ? new ArrayList<>() : child);
//        return map;
//    }
}
