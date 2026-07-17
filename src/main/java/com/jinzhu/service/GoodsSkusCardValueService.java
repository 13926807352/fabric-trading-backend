package com.jinzhu.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.jinzhu.pojo.GoodsSkusCardValue;

import java.util.List;
import java.util.Map;

public interface GoodsSkusCardValueService extends IService<GoodsSkusCardValue> {
    // 分页查询规格值
    IPage<GoodsSkusCardValue> getGoodsSkusCardValueList(Page<GoodsSkusCardValue> page, Map<String, Object> params);

    // 根据规格卡ID查询规格值列表
    List<GoodsSkusCardValue> listByCardId(Long cardId);

    // 批量修改规格值排序
    boolean updateGoodsSkusCardValueSort(List<Long> ids, List<Integer> sorts);

    // 物理删除规格值
    boolean destroyGoodsSkusCardValue(List<Long> ids);
}