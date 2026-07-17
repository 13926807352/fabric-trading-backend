package com.jinzhu.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.dao.UserLevelMapper;
import com.jinzhu.pojo.UserLevel;
import com.jinzhu.service.UserLevelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 用户等级Service实现类
 */
@Service
@Transactional
public class UserLevelServiceImpl implements UserLevelService {

    @Autowired
    private UserLevelMapper userLevelMapper;

    // 每页默认条数（可配置到配置文件，此处简化）
    private static final Integer PAGE_SIZE = 10;

    @Override
    public List<UserLevel> getUserLevelList(Integer page) {
        Integer offset = (page - 1) * PAGE_SIZE;
        return userLevelMapper.selectPageByOffset(offset, PAGE_SIZE);
    }


    @Override
    public IPage<UserLevel> page(Page<UserLevel> pageParam, Object o) {
        return userLevelMapper.selectPage(pageParam, null);
    }

    @Override
    public void createUserLevel(UserLevel userLevel) {
        if (userLevel.getStatus() == null) {
            userLevel.setStatus(1);
        }
        userLevelMapper.insert(userLevel);
    }

    @Override
    public void updateUserLevel(Long id, UserLevel userLevel) {
        userLevel.setId(id);
        userLevelMapper.updateById(userLevel);
    }

    @Override
    public void deleteUserLevel(Long id) {
        userLevelMapper.deleteById(id);
    }

    @Override
    public void updateUserLevelStatus(Long id, Integer status) {
        userLevelMapper.updateStatus(id, status);
    }

    @Override
    public void setUserLevelRules(Long id, String ruleIds) {
        userLevelMapper.setRules(id, ruleIds);
    }
}
