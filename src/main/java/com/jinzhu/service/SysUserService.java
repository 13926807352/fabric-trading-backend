package com.jinzhu.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.jinzhu.pojo.SysUser;

import java.util.Map;

/**
 * 用户服务接口
 */
public interface SysUserService extends IService<SysUser> {
    /**
     * 分页查询用户列表
     */
    IPage<SysUser> getUserList(Page<SysUser> page, Map<String, Object> params);

    /**
     * 更新用户状态
     */
    boolean updateUserStatus(Long id, Integer status);

    /**
     * 新增用户
     */
    boolean createUser(SysUser sysUser);

    /**
     * 修改用户信息
     */
    boolean updateUser(Long id, SysUser sysUser);

    /**
     * 删除用户（逻辑删除/物理删除，此处为物理删除，可根据需求调整）
     */
    boolean deleteUser(Long id);
}