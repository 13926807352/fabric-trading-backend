package com.jinzhu.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jinzhu.pojo.Manager;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 管理员Mapper接口
 */
@Mapper
public interface ManagerMapper extends BaseMapper<Manager> {

    /**
     * 根据用户名查询管理员
     * @param username 用户名
     * @return 管理员实体
     */
    Manager selectByUsername(@Param("username") String username);

    /**
     * 关键词搜索管理员
     * @param keyword 关键词
     * @param status 状态（可选）
     * @return 管理员列表
     */
    List<Manager> selectByKeyword(@Param("keyword") String keyword, @Param("status") Integer status);
}
