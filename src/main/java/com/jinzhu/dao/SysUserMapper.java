package com.jinzhu.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.pojo.SysUser;
import org.apache.ibatis.annotations.Param;

import java.util.Map;

/**
 * 用户Mapper接口
 */
public interface SysUserMapper extends BaseMapper<SysUser> {
    /**
     * 分页查询用户列表（支持多条件筛选）
     */
    IPage<SysUser> selectUserPage(Page<SysUser> page, @Param("params") Map<String, Object> params);

    /**
     * 更新用户状态
     */
    int updateUserStatus(@Param("id") Long id, @Param("status") Integer status);
}