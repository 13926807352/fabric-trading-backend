package com.jinzhu.service;

import com.jinzhu.dto.Statistics2DTO;
import com.jinzhu.pojo.Statistics1;
import com.jinzhu.pojo.Statistics2;
import com.jinzhu.pojo.Statistics3;
import java.util.List;

/**
 * 统计服务接口
 */
public interface StatisticsService {

    /**
     * 获取商品和订单统计信息
     * @return 统计数据
     */
    Statistics2DTO getGoodsAndOrderStatistics();

    /**
     * 获取统计1（基础概览）
     * @return 基础概览统计数据
     */
    Statistics1 getStatistics1();

    /**
     * 获取统计2（趋势数据）
     * @return 趋势统计数据列表
     */
    List<Statistics2> getStatistics2();

    /**
     * 获取统计3（维度分类数据）
     * @param type 维度类型
     * @return 维度分类统计数据列表
     */
    List<Statistics3> getStatistics3(String type);
}