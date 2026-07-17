package com.jinzhu.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.pojo.GoodsSkus;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Repository
public interface GoodsSkusMapper extends BaseMapper<GoodsSkus> {
    // 分页查询商品SKU
    Page<GoodsSkus> selectGoodsSkusPage(Page<GoodsSkus> page, Map<String, Object> params);

    // 批量更新SKU库存
    int updateStockBatch(List<Long> ids, Integer stock);

    // 批量更新SKU价格
    int updatePriceBatch(List<Long> ids, BigDecimal price);

    // 根据商品ID删除SKU
    int deleteByGoodsId(Long goodsId);

    // 根据商品ID查询SKU列表
    List<GoodsSkus> selectByGoodsId(Long goodsId);

    // 根据规格值ID集合查询SKU
    List<GoodsSkus> selectBySpecValueIds(String specValueIds);
}
