package com.jinzhu.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jinzhu.pojo.Role;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 角色Mapper接口
 */
@Mapper
public interface RoleMapper extends BaseMapper<Role> {
    /**
     * 分页查询角色列表
     * @param page 页码（前端传参，需转换为分页偏移量）
     * @param pageSize 每页条数（默认10）
     * @return 角色列表
     */
    List<Role> selectRoleList(@Param("page") Integer page, @Param("pageSize") Integer pageSize);

    /**
     * 新增角色
     * @param role 角色实体
     * @return 受影响行数
     */
    int insertRole(Role role);

    /**
     * 修改角色
     * @param role 角色实体
     * @return 受影响行数
     */
    int updateRole(Role role);

    /**
     * 删除角色
     * @param id 角色ID
     * @return 受影响行数
     */
    int deleteRoleById(@Param("id") Long id);

    /**
     * 修改角色状态
     * @param id 角色ID
     * @param status 状态 1-启用 0-禁用
     * @return 受影响行数
     */
    int updateRoleStatus(@Param("id") Long id, @Param("status") Integer status);

    /**
     * 配置角色权限规则
     * @param id 角色ID
     * @param ruleIds 权限规则ID集合（逗号分隔）
     * @return 受影响行数
     */
    int setRoleRules(@Param("id") Long id, @Param("ruleIds") String ruleIds);

    /**
     * 根据ID查询角色
     * @param id 角色ID
     * @return 角色实体
     */
    Role selectRoleById(@Param("id") Long id);
}
