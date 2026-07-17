package com.jinzhu.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.pojo.UserBill;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserBillMapper extends BaseMapper<UserBill> {
    // 分页查询分销订单账单
    IPage<UserBill> getAgentOrderList(Page<UserBill> page, @Param("query") String query);
}