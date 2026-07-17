package com.jinzhu.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.jinzhu.pojo.GoodsSkusCard;

import java.util.List;
import java.util.Map;

public interface GoodsSkusCardService extends IService<GoodsSkusCard> {
    // 分页查询规格卡
    IPage<GoodsSkusCard> getGoodsSkusCardList(Page<GoodsSkusCard> page, Map<String, Object> params);

    // 批量修改规格卡排序
    boolean updateGoodsSkusCardSort(List<Long> ids, List<Integer> sorts);

    // 物理删除规格卡
    boolean destroyGoodsSkusCard(List<Long> ids);
}