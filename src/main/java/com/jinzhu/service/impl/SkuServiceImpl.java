package com.jinzhu.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jinzhu.dao.SkuMapper;
import com.jinzhu.pojo.Sku;
import com.jinzhu.service.SkuService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SkuServiceImpl extends ServiceImpl<SkuMapper, Sku> implements SkuService {

    /**
     * 分页查询规格列表（兼容Page对象入参）
     * @param page 分页对象（包含页码、每页条数）
     * @return 分页结果
     */
    @Override
    public IPage<Sku> getSkuList(Page<Sku> page) {
        // 直接使用传入的分页对象（包含前端指定的页码、每页条数）
        return baseMapper.selectSkuPage(page);
    }

    /**
     * 批量删除规格
     * @param ids 规格ID集合
     * @return 是否成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteBatch(Long[] ids) {
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    /**
     * 更新规格状态
     * @param id 规格ID
     * @param status 状态（1-启用，0-禁用）
     * @return 是否成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateSkuStatus(Long id, Integer status) {
        Sku sku = new Sku();
        sku.setId(id);
        sku.setStatus(status);
        return updateById(sku);
    }

    // 新增：根据商品ID删除SKU
    @Override
    public void removeByGoodsId(Long goodsId) {
        LambdaQueryWrapper<Sku> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Sku::getGoodsId, goodsId);
        this.remove(wrapper);
    }
}