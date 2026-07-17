package com.jinzhu.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jinzhu.dao.GoodsSkusCardMapper;
import com.jinzhu.pojo.GoodsSkusCard;
import com.jinzhu.service.GoodsSkusCardService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Map;

@Service
public class GoodsSkusCardServiceImpl extends ServiceImpl<GoodsSkusCardMapper, GoodsSkusCard> implements GoodsSkusCardService {

    @Override
    public IPage<GoodsSkusCard> getGoodsSkusCardList(Page<GoodsSkusCard> page, Map<String, Object> params) {
        return baseMapper.selectGoodsSkusCardPage(page, params);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateGoodsSkusCardSort(List<Long> ids, List<Integer> sorts) {
        if (CollectionUtils.isEmpty(ids) || CollectionUtils.isEmpty(sorts) || ids.size() != sorts.size()) {
            return false;
        }
        int rows = baseMapper.updateSortBatch(ids, sorts);
        return rows == ids.size();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean destroyGoodsSkusCard(List<Long> ids) {
        return removeByIds(ids);
    }
}