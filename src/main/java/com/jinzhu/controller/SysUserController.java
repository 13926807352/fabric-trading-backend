package com.jinzhu.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.pojo.SysUser;
import com.jinzhu.service.SysUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 用户管理控制器（对接前端user.js接口）
 */
@RestController
@RequestMapping("/api/admin/user")
public class SysUserController {

    private static final Logger log = LoggerFactory.getLogger(SysUserController.class);

    @Autowired
    private SysUserService sysUserService;

    // ... existing code ...

    /**
     * 分页查询用户列表
     * 前端接口：getUserList(page, query) → GET /api/admin/user/{page}?xxx
     */
    @GetMapping("/{page}")
    public Map<String, Object> getUserList(
            @PathVariable Integer page,
            @RequestParam(required = false) Map<String, Object> params) {

        Map<String, Object> result = new HashMap<>();

        try {
            if (page == null || page < 1) {
                page = 1;
            }
            if (params == null) {
                params = new HashMap<>();
            }

            Page<SysUser> pageParam = new Page<>(page, 10);
            IPage<SysUser> userPage = sysUserService.getUserList(pageParam, params);

            // 标准响应格式
            result.put("code", 200);
            result.put("message", "success");

            // 数据对象
            Map<String, Object> data = new HashMap<>();
            List<SysUser> records = userPage.getRecords();
            data.put("list", records != null ? records : new ArrayList<>());
            data.put("count", userPage.getTotal());
            data.put("page", userPage.getCurrent());
            data.put("size", userPage.getSize());

            result.put("data", data);

            // 同时直接将数据字段放在根级别，兼容前端拦截器已提取 data 的情况
            result.put("list", records != null ? records : new ArrayList<>());
            result.put("count", userPage.getTotal());
            result.put("page", userPage.getCurrent());
            result.put("size", userPage.getSize());

        } catch (Exception e) {
            log.error("查询用户列表失败", e);
            result.put("code", 500);
            result.put("message", "查询失败：" + e.getMessage());

            Map<String, Object> data = new HashMap<>();
            data.put("list", new ArrayList<>());
            data.put("count", 0);
            data.put("page", page != null && page > 0 ? page : 1);
            data.put("size", 10);
            result.put("data", data);

            // 异常情况下也在根级别提供空数据
            result.put("list", new ArrayList<>());
            result.put("count", 0);
            result.put("page", page != null && page > 0 ? page : 1);
            result.put("size", 10);
        }

        return result;
    }

// ... existing code ...






    /**
     * 更新用户状态
     * 前端接口：updateUserStatus(id, status) → POST /api/admin/user/{id}/update_status
     */
    @PostMapping("/{id}/update_status")
    public Map<String, Object> updateUserStatus(
            @PathVariable Long id,
            @RequestBody Map<String, Integer> params) {

        Map<String, Object> result = new HashMap<>();
        try {
            Integer status = params.get("status");
            boolean success = sysUserService.updateUserStatus(id, status);

            result.put("code", success ? 200 : 500);
            result.put("message", success ? "更新成功" : "更新失败");
            result.put("success", success);
        } catch (Exception e) {
            log.error("更新用户状态失败", e);
            result.put("code", 500);
            result.put("message", "更新失败：" + e.getMessage());
            result.put("success", false);
        }
        return result;
    }

    /**
     * 新增用户
     * 前端接口：createUser(data) → POST /api/admin/user
     */
    @PostMapping
    public Map<String, Object> createUser(@RequestBody SysUser sysUser) {
        Map<String, Object> result = new HashMap<>();
        try {
            boolean success = sysUserService.createUser(sysUser);

            result.put("code", success ? 200 : 500);
            result.put("message", success ? "创建成功" : "创建失败");
            result.put("success", success);
        } catch (Exception e) {
            log.error("创建用户失败", e);
            result.put("code", 500);
            result.put("message", "创建失败：" + e.getMessage());
            result.put("success", false);
        }
        return result;
    }

    /**
     * 修改用户信息
     * 前端接口：updateUser(id, data) → POST /api/admin/user/{id}
     */
    @PostMapping("/{id}")
    public Map<String, Object> updateUser(
            @PathVariable Long id,
            @RequestBody SysUser sysUser) {

        Map<String, Object> result = new HashMap<>();
        try {
            boolean success = sysUserService.updateUser(id, sysUser);

            result.put("code", success ? 200 : 500);
            result.put("message", success ? "更新成功" : "更新失败");
            result.put("success", success);
        } catch (Exception e) {
            log.error("更新用户信息失败", e);
            result.put("code", 500);
            result.put("message", "更新失败：" + e.getMessage());
            result.put("success", false);
        }
        return result;
    }

    /**
     * 删除用户
     * 前端接口：deleteUser(id) → POST /api/admin/user/{id}/delete
     */
    @PostMapping("/{id}/delete")
    public Map<String, Object> deleteUser(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            boolean success = sysUserService.deleteUser(id);

            result.put("code", success ? 200 : 500);
            result.put("message", success ? "删除成功" : "删除失败");
            result.put("success", success);
        } catch (Exception e) {
            log.error("删除用户失败", e);
            result.put("code", 500);
            result.put("message", "删除失败：" + e.getMessage());
            result.put("success", false);
        }
        return result;
    }
}
