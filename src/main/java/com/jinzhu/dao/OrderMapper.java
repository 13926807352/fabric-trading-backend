package com.jinzhu.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.pojo.Order;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.Map;

/**
 * 订单Mapper接口
 */
@Repository
public interface OrderMapper extends BaseMapper<Order> {
    /**
     * 分页查询订单（支持多条件筛选）
     * @param page 分页对象
     * @param params 筛选参数
     * @return 分页订单列表
     */
    IPage<Order> selectOrderPage(Page<Order> page, @Param("params") Map<String, Object> params);
}