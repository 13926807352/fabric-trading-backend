package com.jinzhu.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.pojo.UserLevel;
import java.util.List;

/**
 * 用户等级Service接口
 */
public interface UserLevelService {
    /**
     * 分页查询用户等级列表
     * @param page 页码（前端传的页码，适配前端分页逻辑）
     * @return 等级列表
     */
    List<UserLevel> getUserLevelList(Integer page);

    /**
     * 创建用户等级
     * @param userLevel 等级对象
     */
    void createUserLevel(UserLevel userLevel);

    /**
     * 更新用户等级
     * @param id 等级ID
     * @param userLevel 等级对象
     */
    void updateUserLevel(Long id, UserLevel userLevel);

    /**
     * 删除用户等级
     * @param id 等级ID
     */
    void deleteUserLevel(Long id);

    /**
     * 更新用户等级状态
     * @param id 等级ID
     * @param status 状态
     */
    void updateUserLevelStatus(Long id, Integer status);

    /**
     * 设置用户等级关联规则
     * @param id 等级ID
     * @param ruleIds 规则ID集合（逗号分隔）
     */
    void setUserLevelRules(Long id, String ruleIds);

    IPage<UserLevel> page(Page<UserLevel> pageParam, Object o);
}