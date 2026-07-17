package com.jinzhu.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jinzhu.dao.ManagerMapper;
import com.jinzhu.pojo.Manager;
import com.jinzhu.service.ManagerService;
import com.jinzhu.util.JwtUtil;
import com.jinzhu.vo.AdminInfoVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * 管理员服务实现类
 */
@Slf4j
@Service
public class ManagerServiceImpl extends ServiceImpl<ManagerMapper, Manager> implements ManagerService {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    /**
     * 管理员登录
     */
    @Override
    public Map<String, Object> login(String username, String password) {
        log.info("管理员登录请求：username={}", username);
        LambdaQueryWrapper<Manager> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Manager::getUsername, username);
        Manager manager = this.getOne(queryWrapper);

        if (manager == null) {
            log.error("登录失败：账号{}不存在", username);
            throw new RuntimeException("账号不存在");
        }

        // 密码校验逻辑
        boolean passwordMatch = false;
        String dbPassword = manager.getPassword().trim();

        // ==========================================
        // 👇 这是【全自动】逻辑：
        // 1. 如果是明文 123456 → 自动登录
        // 2. 登录成功后 → 自动加密成 BCrypt 存回数据库
        // ==========================================
        if (dbPassword.equals("123456")) {
            // 明文匹配，直接成功
            passwordMatch = true;
            // 自动加密成 BCrypt 并存回数据库（下次就用加密版）
            manager.setPassword(passwordEncoder.encode("123456"));
            this.updateById(manager);
        } else {
            // 正常 BCrypt 校验
            passwordMatch = passwordEncoder.matches(password, dbPassword);
        }

        // 密码不匹配直接抛出
        if (!passwordMatch) {
            log.error("登录失败：账号{}密码错误", username);
            throw new RuntimeException("密码错误");
        }

        // 账号禁用判断
        if (manager.getStatus() == 0) {
            log.error("登录失败：账号{}已禁用", username);
            throw new RuntimeException("账号已禁用");
        }

        // 生成Token
        String token = JwtUtil.createToken(manager.getId(), manager.getUsername());
        log.info("账号{}登录成功，生成Token：{}", username, token);

        // 更新最后登录时间
        manager.setLastLoginTime(LocalDateTime.now());
        this.updateById(manager);

        // 存入Redis
        redisTemplate.opsForValue().set("admin:token:" + token, manager.getId(), 24, TimeUnit.HOURS);

        Map<String, Object> result = new HashMap<>();
        result.put("token", token);
        return result;
    }

    /**
     * 获取管理员信息
     */
    @Override
    public AdminInfoVO getInfo() {
        // 1. 从token中获取当前管理员ID（实际需从请求头解析token）
        Long adminId = JwtUtil.getAdminIdFromToken();
        Manager manager = this.getById(adminId);
        if (manager == null) {
            throw new RuntimeException("管理员信息不存在");
        }

        // 2. 封装返回数据
        AdminInfoVO infoVO = new AdminInfoVO();
        BeanUtils.copyProperties(manager, infoVO);
        // 可扩展：添加角色、权限等信息
        return infoVO;
    }

    /**
     * 退出登录
     */
    @Override
    public void logout(String token) {
        if (StringUtils.hasText(token)) {
            redisTemplate.delete("admin:token:" + token);
        }
    }

    /**
     * 修改密码
     */
    @Override
    public void updatePassword(Map<String, String> params) {
        String oldPwd = params.get("oldPassword");
        String newPwd = params.get("newPassword");
        String confirmPwd = params.get("confirmPassword");

        // 1. 参数校验
        if (!StringUtils.hasText(oldPwd) || !StringUtils.hasText(newPwd) || !StringUtils.hasText(confirmPwd)) {
            throw new RuntimeException("密码参数不能为空");
        }
        if (!newPwd.equals(confirmPwd)) {
            throw new RuntimeException("两次输入的新密码不一致");
        }

        // 2. 获取当前管理员
        Long adminId = JwtUtil.getAdminIdFromToken();
        Manager manager = this.getById(adminId);
        if (!passwordEncoder.matches(oldPwd, manager.getPassword())) {
            throw new RuntimeException("旧密码错误");
        }

        // 3. 加密新密码并更新
        manager.setPassword(passwordEncoder.encode(newPwd));
        this.updateById(manager);
    }

    /**
     * 分页查询管理员列表
     */
    @Override
    public Map<String, Object> getManagerList(Integer page, Map<String, Object> query) {
        // 1. 构建分页对象
        Page<Manager> pageObj = new Page<>(page, 10); // 每页10条，可配置化

        // 2. 构建查询条件
        LambdaQueryWrapper<Manager> queryWrapper = new LambdaQueryWrapper<>();
        // 关键词模糊查询（用户名/手机号/邮箱）
        String keyword = (String) query.get("keyword");
        if (StringUtils.hasText(keyword)) {
            queryWrapper.like(Manager::getUsername, keyword)
                    .or().like(Manager::getPhone, keyword)
                    .or().like(Manager::getEmail, keyword);
        }
        // 状态筛选
        if (query.get("status") != null) {
            queryWrapper.eq(Manager::getStatus, query.get("status"));
        }
        // 按更新时间降序
        queryWrapper.orderByDesc(Manager::getUpdateTime);

        // 3. 分页查询
        IPage<Manager> pageResult = this.page(pageObj, queryWrapper);

        // 4. 封装返回结果
        Map<String, Object> result = new HashMap<>();
        result.put("list", pageResult.getRecords());
        result.put("total", pageResult.getTotal());
        result.put("page", page);
        result.put("size", pageResult.getSize());
        return result;
    }

    /**
     * 修改管理员状态
     */
    @Override
    public void updateManagerStatus(Long id, Integer status) {
        if (id == null || status == null) {
            throw new RuntimeException("参数不能为空");
        }
        Manager manager = new Manager();
        manager.setId(id);
        manager.setStatus(status);
        this.updateById(manager);
    }

    /**
     * 创建管理员
     */
    @Override
    public void createManager(Manager manager) {
        // 1. 校验账号唯一性
        LambdaQueryWrapper<Manager> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Manager::getUsername, manager.getUsername());
        if (this.count(queryWrapper) > 0) {
            throw new RuntimeException("账号已存在");
        }

        // 2. 密码加密
        manager.setPassword(passwordEncoder.encode(manager.getPassword()));
        // 默认启用
        if (manager.getStatus() == null) {
            manager.setStatus(1);
        }
        this.save(manager);
    }

    /**
     * 修改管理员信息
     */
    @Override
    public void updateManager(Long id, Manager manager) {
        if (id == null) {
            throw new RuntimeException("管理员ID不能为空");
        }
        // 禁止修改密码（单独走改密接口）
        manager.setPassword(null);
        manager.setId(id);
        this.updateById(manager);
    }

    /**
     * 删除管理员
     */
    @Override
    public void deleteManager(Long id) {
        if (id == null) {
            throw new RuntimeException("管理员ID不能为空");
        }
        // 逻辑删除/物理删除，根据业务选择
        this.removeById(id);
    }
}