package com.jinzhu.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.pojo.GoodsBanner;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface GoodsBannerMapper extends BaseMapper<GoodsBanner> {
    // 分页查询商品轮播图
    Page<GoodsBanner> selectGoodsBannerPage(Page<GoodsBanner> page, Map<String, Object> params);

    // 批量修改轮播图排序
    int updateSortBatch(List<Long> ids, List<Integer> sorts);

    // 根据商品ID删除轮播图
    int deleteByGoodsId(Long goodsId);

    // 根据商品ID查询轮播图（按排序升序）
    List<GoodsBanner> selectByGoodsId(Long goodsId);
}
