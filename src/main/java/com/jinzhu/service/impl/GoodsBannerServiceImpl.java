package com.jinzhu.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jinzhu.dao.GoodsBannerMapper;
import com.jinzhu.pojo.GoodsBanner;
import com.jinzhu.service.GoodsBannerService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Map;

@Service
public class GoodsBannerServiceImpl extends ServiceImpl<GoodsBannerMapper, GoodsBanner> implements GoodsBannerService {

    @Override
    public IPage<GoodsBanner> getGoodsBannerList(Page<GoodsBanner> page, Map<String, Object> params) {
        return baseMapper.selectGoodsBannerPage(page, params);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateGoodsBannerSort(List<Long> ids, List<Integer> sorts) {
        if (CollectionUtils.isEmpty(ids) || CollectionUtils.isEmpty(sorts) || ids.size() != sorts.size()) {
            return false;
        }
        int rows = baseMapper.updateSortBatch(ids, sorts);
        return rows == ids.size();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteByGoodsId(Long goodsId) {
        int rows = baseMapper.deleteByGoodsId(goodsId);
        return rows > 0;
    }

    // ... existing code ...
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean destroyGoodsBanner(List<Long> ids) {
        return removeByIds(ids);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean setGoodsBanner(Long goodsId, List<GoodsBanner> banners) {
        // 先删除该商品的所有轮播图
        deleteByGoodsId(goodsId);
        // 如果新的轮播图列表为空，直接返回成功
        if (CollectionUtils.isEmpty(banners)) {
            return true;
        }
        // 设置商品ID并批量保存新的轮播图
        for (GoodsBanner banner : banners) {
            banner.setGoodsId(goodsId);
            banner.setId(null); // 确保是新插入的记录
        }
        return saveBatch(banners);
    }
}
