package com.jinzhu.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jinzhu.pojo.Manager;
import com.jinzhu.vo.AdminInfoVO;

import java.util.Map;

/**
 * 管理员服务接口
 */
public interface ManagerService extends IService<Manager> {
    /**
     * 管理员登录
     * @param username 账号
     * @param password 密码
     * @return 登录结果（token等）
     */
    Map<String, Object> login(String username, String password);

    /**
     * 获取管理员信息
     * @return 管理员信息
     */
    AdminInfoVO getInfo();

    /**
     * 管理员退出登录
     * @param token 令牌
     */
    void logout(String token);

    /**
     * 修改密码
     * @param params 密码修改参数（旧密码、新密码等）
     */
    void updatePassword(Map<String, String> params);

    /**
     * 分页查询管理员列表
     * @param page 页码
     * @param query 查询条件
     * @return 分页结果
     */
    Map<String, Object> getManagerList(Integer page, Map<String, Object> query);

    /**
     * 修改管理员状态
     * @param id 管理员ID
     * @param status 状态
     */
    void updateManagerStatus(Long id, Integer status);

    /**
     * 创建管理员
     * @param manager 管理员信息
     */
    void createManager(Manager manager);

    /**
     * 修改管理员信息
     * @param id 管理员ID
     * @param manager 管理员信息
     */
    void updateManager(Long id, Manager manager);

    /**
     * 删除管理员
     * @param id 管理员ID
     */
    void deleteManager(Long id);
}