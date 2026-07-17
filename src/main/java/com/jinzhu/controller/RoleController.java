package com.jinzhu.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.pojo.Role;
import com.jinzhu.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 角色控制器（与前端接口一一对应）
 */
@RestController
@RequestMapping("/api/admin/role")
public class RoleController {

    @Autowired
    private RoleService roleService;

    /**
     * 分页查询角色列表
     * 前端接口：GET /admin/role/{page}
     */
    @GetMapping("/{page}")
    public Map<String, Object> getRoleList(@PathVariable Integer page,
                                           @RequestParam(required = false) Map<String, Object> params) {
        if (page == null || page < 1) {
            page = 1;
        }
        if (params == null) {
            params = new HashMap<>();
        }

        Page<Role> pageParam = new Page<>(page, 10);
        IPage<Role> resultPage = roleService.getRoleListPage(pageParam, params);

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
     * 新增角色
     * 前端接口：POST /admin/role
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> createRole(@RequestBody Role role) {
        Map<String, Object> result = new HashMap<>();
        try {
            boolean success = roleService.createRole(role);
            result.put("success", success);
            result.put("msg", success ? "新增角色成功" : "新增角色失败");
            return ResponseEntity.ok(result);
        } catch (IllegalArgumentException e) {
            result.put("success", false);
            result.put("msg", e.getMessage());
            return ResponseEntity.badRequest().body(result);
        } catch (Exception e) {
            result.put("success", false);
            result.put("msg", "系统异常：" + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(result);
        }
    }

    // ... existing code ...

    /**
     * 修改角色
     * 前端接口：POST /admin/role/{id}
     */
    @PostMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateRole(@PathVariable Long id, @RequestBody Role role) {
        Map<String, Object> result = new HashMap<>();
        try {
            boolean success = roleService.updateRole(id, role);
            result.put("success", success);
            result.put("msg", success ? "修改角色成功" : "修改角色失败");
            return ResponseEntity.ok(result);
        } catch (RuntimeException e) {
            result.put("success", false);
            result.put("msg", e.getMessage());
            return ResponseEntity.badRequest().body(result);
        } catch (Exception e) {
            result.put("success", false);
            result.put("msg", "系统异常：" + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(result);
        }
    }

    /**
     * 删除角色
     * 前端接口：POST /admin/role/{id}/delete
     */
    @PostMapping("/{id}/delete")
    public ResponseEntity<Map<String, Object>> deleteRole(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            boolean success = roleService.deleteRole(id);
            result.put("success", success);
            result.put("msg", success ? "删除角色成功" : "删除角色失败");
            return ResponseEntity.ok(result);
        } catch (RuntimeException e) {
            result.put("success", false);
            result.put("msg", e.getMessage());
            return ResponseEntity.badRequest().body(result);
        } catch (Exception e) {
            result.put("success", false);
            result.put("msg", "系统异常：" + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(result);
        }
    }

    /**
     * 修改角色状态
     * 前端接口：POST /admin/role/{id}/update_status
     */
    @PostMapping("/{id}/update_status")
    public ResponseEntity<Map<String, Object>> updateRoleStatus(@PathVariable Long id, @RequestBody Map<String, Integer> params) {
        Map<String, Object> result = new HashMap<>();
        Integer status = params.get("status");
        try {
            boolean success = roleService.updateRoleStatus(id, status);
            result.put("success", success);
            result.put("msg", success ? "修改角色状态成功" : "修改角色状态失败");
            return ResponseEntity.ok(result);
        } catch (RuntimeException e) {
            result.put("success", false);
            result.put("msg", e.getMessage());
            return ResponseEntity.badRequest().body(result);
        } catch (Exception e) {
            result.put("success", false);
            result.put("msg", "系统异常：" + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(result);
        }
    }

    /**
     * 配置角色权限规则
     * 前端接口：POST /admin/role/set_rules
     */
    @PostMapping("/set_rules")
    public ResponseEntity<Map<String, Object>> setRoleRules(@RequestBody Map<String, String> params) {
        Map<String, Object> result = new HashMap<>();
        Long id = Long.parseLong(params.get("id"));
        String ruleIds = params.get("rule_ids");
        try {
            boolean success = roleService.setRoleRules(id, ruleIds);
            result.put("success", success);
            result.put("msg", success ? "配置角色权限成功" : "配置角色权限失败");
            return ResponseEntity.ok(result);
        } catch (RuntimeException e) {
            result.put("success", false);
            result.put("msg", e.getMessage());
            return ResponseEntity.badRequest().body(result);
        } catch (Exception e) {
            result.put("success", false);
            result.put("msg", "系统异常：" + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(result);
        }
    }
}
