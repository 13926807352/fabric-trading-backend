package com.jinzhu.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.dao.RoleMapper;
import com.jinzhu.pojo.Role;
import com.jinzhu.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Map;

/**
 * 角色Service实现类
 */
@Service
public class RoleServiceImpl implements RoleService {
    // 每页默认条数
    private static final Integer PAGE_SIZE = 10;

    @Autowired
    private RoleMapper roleMapper;

    @Override
    public List<Role> getRoleList(Integer page) {
        Integer offset = (page - 1) * PAGE_SIZE;
        return roleMapper.selectRoleList(offset, PAGE_SIZE);
    }

    @Override
    public IPage<Role> getRoleListPage(Page<Role> page, Map<String, Object> params) {
        QueryWrapper<Role> queryWrapper = new QueryWrapper<>();

        if (params != null) {
            String name = (String) params.get("name");
            if (StringUtils.hasText(name)) {
                queryWrapper.like("name", name);
            }

            Integer status = (Integer) params.get("status");
            if (status != null) {
                queryWrapper.eq("status", status);
            }
        }

        queryWrapper.orderByDesc("create_time");

        return roleMapper.selectPage(page, queryWrapper);
    }

    @Override
    public boolean createRole(Role role) {
        if (!StringUtils.hasText(role.getName())) {
            throw new IllegalArgumentException("角色名称不能为空");
        }
        if (role.getStatus() == null) {
            role.setStatus(1);
        }
        return roleMapper.insertRole(role) > 0;
    }

    @Override
    public boolean updateRole(Long id, Role role) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("角色ID不能为空");
        }
        Role existRole = roleMapper.selectRoleById(id);
        if (existRole == null) {
            throw new RuntimeException("角色不存在");
        }
        role.setId(id);
        return roleMapper.updateRole(role) > 0;
    }

    @Override
    public boolean deleteRole(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("角色ID不能为空");
        }
        Role existRole = roleMapper.selectRoleById(id);
        if (existRole == null) {
            throw new RuntimeException("角色不存在");
        }
        return roleMapper.deleteRoleById(id) > 0;
    }

    @Override
    public boolean updateRoleStatus(Long id, Integer status) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("角色ID不能为空");
        }
        if (status == null || (status != 0 && status != 1)) {
            throw new IllegalArgumentException("状态值必须为0或1");
        }
        Role existRole = roleMapper.selectRoleById(id);
        if (existRole == null) {
            throw new RuntimeException("角色不存在");
        }
        return roleMapper.updateRoleStatus(id, status) > 0;
    }

    @Override
    public boolean setRoleRules(Long id, String ruleIds) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("角色ID不能为空");
        }
        Role existRole = roleMapper.selectRoleById(id);
        if (existRole == null) {
            throw new RuntimeException("角色不存在");
        }
        return roleMapper.setRoleRules(id, ruleIds) > 0;
    }
}
