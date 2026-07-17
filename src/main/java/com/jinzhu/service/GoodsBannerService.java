package com.jinzhu.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.jinzhu.pojo.GoodsBanner;

import java.util.List;
import java.util.Map;

public interface GoodsBannerService extends IService<GoodsBanner> {
    // 分页查询商品轮播图
    IPage<GoodsBanner> getGoodsBannerList(Page<GoodsBanner> page, Map<String, Object> params);

    // 批量修改轮播图排序
    boolean updateGoodsBannerSort(List<Long> ids, List<Integer> sorts);

    // 根据商品ID删除轮播图
    boolean deleteByGoodsId(Long goodsId);

    // 物理删除轮播图
    boolean destroyGoodsBanner(List<Long> ids);

    // 设置商品轮播图（先删除旧的，再添加新的）
    boolean setGoodsBanner(Long goodsId, List<GoodsBanner> banners);
}