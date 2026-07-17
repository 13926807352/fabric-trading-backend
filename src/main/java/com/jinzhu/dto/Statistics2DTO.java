package com.jinzhu.dto;

import lombok.Data;
import java.io.Serializable;

/**
 * 商品和订单统计DTO
 */
@Data
public class Statistics2DTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 商品总数
     */
    private Long goodsCount;

    /**
     * 订单总数
     */
    private Long orderCount;

    /**
     * 订单总金额
     */
    private Double totalAmount;

    /**
     * 今日新增商品数
     */
    private Long todayGoodsCount;

    /**
     * 今日新增订单数
     */
    private Long todayOrderCount;

    /**
     * 今日订单金额
     */
    private Double todayAmount;

    @Override
    public String toString() {
        return "Statistics2DTO{" +
                "goodsCount=" + goodsCount +
                ", orderCount=" + orderCount +
                ", totalAmount=" + totalAmount +
                ", todayGoodsCount=" + todayGoodsCount +
                ", todayOrderCount=" + todayOrderCount +
                ", todayAmount=" + todayAmount +
                '}';
    }
}