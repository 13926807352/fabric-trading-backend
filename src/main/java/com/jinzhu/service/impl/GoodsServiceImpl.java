package com.jinzhu.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jinzhu.dao.GoodsMapper;
import com.jinzhu.pojo.Goods;
import com.jinzhu.service.GoodsService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class GoodsServiceImpl extends ServiceImpl<GoodsMapper, Goods> implements GoodsService {

    @Override
    public IPage<Goods> getGoodsList(Page<Goods> page, Map<String, Object> params) {
        // 使用 Mapper.xml 中定义的自定义分页查询方法
        return baseMapper.selectGoodsPage(page, params);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateGoodsStatus(List<Long> ids, Integer status) {
        int rows = baseMapper.updateStatusBatch(ids, status);
        return rows == ids.size();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean restoreGoods(List<Long> ids) {
        // 恢复软删除：将deleted置为0
        return updateBatchById(ids.stream().map(id -> {
            Goods goods = new Goods();
            goods.setId(id);
            goods.setDeleted(0);
            return goods;
        }).collect(Collectors.toList()));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean destroyGoods(List<Long> ids) {
        // 物理删除
        return removeByIds(ids);
    }
}
