package com.jinzhu.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.pojo.Role;
import java.util.List;
import java.util.Map;

/**
 * 角色Service接口
 */
public interface RoleService {
    /**
     * 分页查询角色列表
     * @param page 页码（前端传参，从1开始）
     * @return 角色列表
     */
    List<Role> getRoleList(Integer page);

    /**
     * 新增角色
     * @param role 角色实体
     * @return 新增结果
     */
    boolean createRole(Role role);

    /**
     * 修改角色
     * @param id 角色ID
     * @param role 角色实体
     * @return 修改结果
     */
    boolean updateRole(Long id, Role role);

    /**
     * 删除角色
     * @param id 角色ID
     * @return 删除结果
     */
    boolean deleteRole(Long id);

    /**
     * 修改角色状态
     * @param id 角色ID
     * @param status 状态 1-启用 0-禁用
     * @return 修改结果
     */
    boolean updateRoleStatus(Long id, Integer status);

    /**
     * 配置角色权限规则
     * @param id 角色ID
     * @param ruleIds 权限规则ID集合（逗号分隔）
     * @return 配置结果
     */
    boolean setRoleRules(Long id, String ruleIds);

    IPage<Role> getRoleListPage(Page<Role> pageParam, Map<String, Object> params);
}