package com.jinzhu.service.impl;

import com.jinzhu.dto.Statistics2DTO;
import com.jinzhu.dao.Statistics1Mapper;
import com.jinzhu.dao.Statistics2Mapper;
import com.jinzhu.dao.Statistics3Mapper;
import com.jinzhu.pojo.Statistics1;
import com.jinzhu.pojo.Statistics2;
import com.jinzhu.pojo.Statistics3;
import com.jinzhu.service.StatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * 统计服务实现类
 * 融合多维度统计查询 + Redis缓存功能
 */
@Service
public class StatisticsServiceImpl implements StatisticsService {

    // Redis模板（缓存统计数据）
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    // 各统计Mapper注入
    @Resource
    private Statistics1Mapper statistics1Mapper;
    @Resource
    private Statistics2Mapper statistics2Mapper;
    @Resource
    private Statistics3Mapper statistics3Mapper;

    /**
     * 获取统计1（单条最新数据）
     */
    @Override
    public Statistics1 getStatistics1() {
        return statistics1Mapper.selectLatestStatistics1();
    }

    /**
     * 获取统计2列表数据
     */
    @Override
    public List<Statistics2> getStatistics2() {
        return statistics2Mapper.selectStatistics2List();
    }

    /**
     * 根据类型获取统计3列表数据
     */
    @Override
    public List<Statistics3> getStatistics3(String type) {
        return statistics3Mapper.selectStatistics3ByType(type);
    }

    /**
     * 获取商品和订单统计信息（带Redis缓存）
     */
    @Override
    public Statistics2DTO getGoodsAndOrderStatistics() {
        Statistics2DTO statistics = new Statistics2DTO();

        // ========== 替换为实际数据库查询逻辑 ==========
        // 1. 商品总数（示例：替换为真实Mapper查询）
        // statistics.setGoodsCount(goodsMapper.selectCount(null));
        // 2. 订单总数（示例：替换为真实Mapper查询）
        // statistics.setOrderCount(orderMapper.selectCount(null));
        // 3. 订单总金额（示例：替换为真实Mapper查询）
        // statistics.setTotalAmount(orderMapper.sumTotalAmount());
        // 4. 今日新增商品数/订单数/订单金额（示例：替换为真实Mapper查询）
        // statistics.setTodayGoodsCount(goodsMapper.selectTodayCount());
        // statistics.setTodayOrderCount(orderMapper.selectTodayCount());
        // statistics.setTodayAmount(orderMapper.sumTodayAmount());
        // =============================================

        // 临时示例数据（实际使用时删除，替换为上面的真实查询）
        statistics.setGoodsCount(0L);
        statistics.setOrderCount(0L);
        statistics.setTotalAmount(0.0);
        statistics.setTodayGoodsCount(0L);
        statistics.setTodayOrderCount(0L);
        statistics.setTodayAmount(0.0);

        // 将统计数据缓存到Redis，5分钟过期
        String cacheKey = "statistics:goods:order";
        redisTemplate.opsForValue().set(cacheKey, statistics, 5, TimeUnit.MINUTES);

        return statistics;
    }
}