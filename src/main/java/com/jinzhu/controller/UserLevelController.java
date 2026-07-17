package com.jinzhu.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.pojo.UserLevel;
import com.jinzhu.service.UserLevelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 用户等级Controller（对接前端接口）
 */
@RestController
@RequestMapping("/api/admin/user_level")
public class UserLevelController {

    @Autowired
    private UserLevelService userLevelService;

    /**
     * 分页查询用户等级列表
     * 前端接口：GET /admin/user_level/{page}
     */
    @GetMapping("/{page}")
    public Map<String, Object> getUserLevelList(@PathVariable Integer page,
                                                @RequestParam(required = false) Map<String, Object> params) {
        if (params == null) {
            params = new HashMap<>();
        }

        Page<UserLevel> pageParam = new Page<>(page, 10);
        IPage<UserLevel> resultPage = userLevelService.page(pageParam, null);

        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "success");

        Map<String, Object> data = new HashMap<>();
        data.put("list", resultPage.getRecords() != null ? resultPage.getRecords() : Collections.emptyList());
        data.put("count", resultPage.getTotal());
        data.put("page", resultPage.getCurrent());
        data.put("size", resultPage.getSize());

        result.put("data", data);
        return result;
    }

    /**
     * 创建用户等级
     * 前端接口：POST /admin/user_level
     */
    @PostMapping
    public ResponseEntity<Void> createUserLevel(@RequestBody UserLevel userLevel) {
        userLevelService.createUserLevel(userLevel);
        return ResponseEntity.ok().build();
    }

    /**
     * 更新用户等级
     * 前端接口：POST /admin/user_level/{id}
     */
    @PostMapping("/{id}")
    public ResponseEntity<Void> updateUserLevel(@PathVariable Long id, @RequestBody UserLevel userLevel) {
        userLevelService.updateUserLevel(id, userLevel);
        return ResponseEntity.ok().build();
    }

    /**
     * 删除用户等级
     * 前端接口：POST /admin/user_level/{id}/delete
     */
    @PostMapping("/{id}/delete")
    public ResponseEntity<Void> deleteUserLevel(@PathVariable Long id) {
        userLevelService.deleteUserLevel(id);
        return ResponseEntity.ok().build();
    }

    /**
     * 更新用户等级状态
     * 前端接口：POST /admin/user_level/{id}/update_status
     */
    @PostMapping("/{id}/update_status")
    public ResponseEntity<Void> updateUserLevelStatus(@PathVariable Long id, @RequestBody Map<String, Integer> params) {
        Integer status = params.get("status");
        userLevelService.updateUserLevelStatus(id, status);
        return ResponseEntity.ok().build();
    }

    /**
     * 设置用户等级关联规则
     * 前端接口：POST /admin/user_level/set_rules
     */
    @PostMapping("/set_rules")
    public ResponseEntity<Void> setUserLevelRules(@RequestBody Map<String, Object> params) {
        Long id = Long.valueOf(params.get("id").toString());
        String ruleIds = params.get("rule_ids").toString();
        userLevelService.setUserLevelRules(id, ruleIds);
        return ResponseEntity.ok().build();
    }
}