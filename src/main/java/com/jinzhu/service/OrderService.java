package com.jinzhu.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.jinzhu.dto.RefundOrderDTO;
import com.jinzhu.pojo.Order;
import com.jinzhu.pojo.OrderShip;

import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;

/**
 * 订单Service接口
 */
public interface OrderService extends IService<Order> {
    /**
     * 分页查询订单列表
     * @param page 页码
     * @param size 每页条数
     * @param params 筛选参数
     * @return 分页订单数据
     */
    IPage<Order> getOrderList(Long page, Long size, Map<String, Object> params);

    /**
     * 批量删除订单（逻辑删除）
     * @param ids 订单ID集合
     * @return 是否删除成功
     */
    boolean deleteOrder(List<Long> ids);

    /**
     * 导出订单数据
     * @param params 筛选参数
     * @param response 响应对象（输出Excel）
     */
    void exportOrder(Map<String, Object> params, HttpServletResponse response);

    /**
     * 获取订单物流信息
     * @param id 订单ID
     * @return 物流信息
     */
    OrderShip getShipInfo(Long id);

    /**
     * 处理订单退款
     * @param id 订单ID
     * @param dto 退款参数
     * @return 是否退款处理成功
     */
    boolean refundOrder(Long id, RefundOrderDTO dto);
}