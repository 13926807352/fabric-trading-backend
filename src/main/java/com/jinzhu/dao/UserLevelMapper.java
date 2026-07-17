package com.jinzhu.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jinzhu.pojo.UserLevel;
import org.apache.ibatis.annotations.*;
import java.util.List;

/**
 * 用户等级Mapper接口
 */
@Mapper
public interface UserLevelMapper extends BaseMapper<UserLevel> {
    /**
     * 分页查询用户等级列表
     * @param size 每页条数
     * @return 等级列表
     */
    List<UserLevel> selectPageByOffset(@Param("offset") Integer offset, @Param("size") Integer size);

    /**
     * 新增用户等级
     * @param userLevel 等级对象
     * @return 受影响行数
     */
    int insert(UserLevel userLevel);

    /**
     * 修改用户等级
     * @param userLevel 等级对象
     * @return 受影响行数
     */
    int updateById(UserLevel userLevel);

    /**
     * 删除用户等级（逻辑删除/物理删除，此处用物理删除）
     * @param id 等级ID
     * @return 受影响行数
     */
    int deleteById(Long id);

    /**
     * 修改用户等级状态
     * @param id 等级ID
     * @param status 状态（1-启用，0-禁用）
     * @return 受影响行数
     */
    @Update("UPDATE user_level SET status = #{status}, update_time = NOW() WHERE id = #{id}")
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);

    /**
     * 设置用户等级关联规则
     * @param id 等级ID
     * @param ruleIds 规则ID集合（逗号分隔）
     * @return 受影响行数
     */
    @Update("UPDATE user_level SET rules = #{ruleIds}, update_time = NOW() WHERE id = #{id}")
    int setRules(@Param("id") Long id, @Param("ruleIds") String ruleIds);

    /**
     * 根据ID查询等级信息
     * @param id 等级ID
     * @return 等级对象
     */
    @Select("SELECT * FROM user_level WHERE id = #{id}")
    UserLevel selectById(Long id);
}
