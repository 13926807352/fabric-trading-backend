package com.jinzhu.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.jinzhu.pojo.Goods;

import java.util.List;
import java.util.Map;

public interface GoodsService extends IService<Goods> {
    // 分页查询商品
    IPage<Goods> getGoodsList(Page<Goods> page, Map<String, Object> params);

    // 批量修改商品状态
    boolean updateGoodsStatus(List<Long> ids, Integer status);

    // 恢复软删除商品
    boolean restoreGoods(List<Long> ids);

    // 物理删除商品
    boolean destroyGoods(List<Long> ids);

}