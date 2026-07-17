package com.jinzhu.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.jinzhu.pojo.GoodsSkus;

import java.util.List;
import java.util.Map;

public interface GoodsSkusService extends IService<GoodsSkus> {
    // 分页查询SKU
    IPage<GoodsSkus> getGoodsSkusList(Page<GoodsSkus> page, Map<String, Object> params);

    // 批量修改SKU库存
    boolean updateGoodsSkusStock(List<Long> ids, Integer stock);

    // 批量修改SKU价格
    boolean updateGoodsSkusPrice(List<Long> ids, java.math.BigDecimal price);

    // 物理删除SKU
    boolean destroyGoodsSkus(List<Long> ids);

    // 根据商品ID删除SKU
    void removeByGoodsId(Long goodsId);
}