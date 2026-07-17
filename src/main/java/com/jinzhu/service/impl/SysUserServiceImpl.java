package com.jinzhu.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jinzhu.dao.SysUserMapper;
import com.jinzhu.pojo.SysUser;
import com.jinzhu.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import java.util.Map;

/**
 * 用户服务实现类
 */
@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {

    @Autowired
    private SysUserMapper sysUserMapper;

    /**
     * 分页查询用户列表
     */
    @Override
    public IPage<SysUser> getUserList(Page<SysUser> page, Map<String, Object> params) {
        // 调用 Mapper 的分页查询方法
        IPage<SysUser> result = sysUserMapper.selectUserPage(page, params);
        // 确保返回值不为 null
        return result != null ? result : new Page<>();
    }

    /**
     * 更新用户状态
     */
    @Override
    public boolean updateUserStatus(Long id, Integer status) {
        Assert.notNull(id, "用户ID不能为空");
        Assert.notNull(status, "状态不能为空");
        int rows = sysUserMapper.updateUserStatus(id, status);
        return rows > 0;
    }

    /**
     * 新增用户
     */
    @Override
    public boolean createUser(SysUser sysUser) {
        Assert.notNull(sysUser, "用户信息不能为空");
        Assert.hasText(sysUser.getUsername(), "用户名不能为空");
        Assert.hasText(sysUser.getPassword(), "密码不能为空");
        return this.save(sysUser);
    }

    /**
     * 修改用户信息
     */
    @Override
    public boolean updateUser(Long id, SysUser sysUser) {
        Assert.notNull(id, "用户ID不能为空");
        Assert.notNull(sysUser, "用户信息不能为空");
        sysUser.setId(id); // 确保ID一致
        return this.updateById(sysUser);
    }

    /**
     * 删除用户
     */
    @Override
    public boolean deleteUser(Long id) {
        Assert.notNull(id, "用户ID不能为空");
        return this.removeById(id);
    }
}