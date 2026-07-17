package com.jinzhu.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jinzhu.dao.UserBillMapper;
import com.jinzhu.pojo.UserBill;
import com.jinzhu.service.UserBillService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class UserBillServiceImpl extends ServiceImpl<UserBillMapper, UserBill> implements UserBillService {

    @Resource
    private UserBillMapper userBillMapper;

    @Override
    public IPage<UserBill> getAgentOrderList(Page<UserBill> page, String query) {
        return userBillMapper.getAgentOrderList(page, query);
    }
}