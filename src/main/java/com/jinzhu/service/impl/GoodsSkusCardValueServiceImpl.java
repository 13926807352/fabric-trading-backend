package com.jinzhu.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jinzhu.dao.GoodsSkusCardValueMapper;
import com.jinzhu.pojo.GoodsSkusCardValue;
import com.jinzhu.service.GoodsSkusCardValueService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Map;

@Service
public class GoodsSkusCardValueServiceImpl extends ServiceImpl<GoodsSkusCardValueMapper, GoodsSkusCardValue> implements GoodsSkusCardValueService {

    @Override
    public IPage<GoodsSkusCardValue> getGoodsSkusCardValueList(Page<GoodsSkusCardValue> page, Map<String, Object> params) {
        return baseMapper.selectGoodsSkusCardValuePage(page, params);
    }

    @Override
    public List<GoodsSkusCardValue> listByCardId(Long cardId) {
        return baseMapper.selectByCardId(cardId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateGoodsSkusCardValueSort(List<Long> ids, List<Integer> sorts) {
        if (CollectionUtils.isEmpty(ids) || CollectionUtils.isEmpty(sorts) || ids.size() != sorts.size()) {
            return false;
        }
        int rows = baseMapper.updateSortBatch(ids, sorts);
        return rows == ids.size();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean destroyGoodsSkusCardValue(List<Long> ids) {
        return removeByIds(ids);
    }
}