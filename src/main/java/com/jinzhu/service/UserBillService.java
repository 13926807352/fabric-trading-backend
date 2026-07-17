package com.jinzhu.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.jinzhu.pojo.UserBill;

public interface UserBillService extends IService<UserBill> {
    // 分页查询分销订单账单
    IPage<UserBill> getAgentOrderList(Page<UserBill> page, String query);
}