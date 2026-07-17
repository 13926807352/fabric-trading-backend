package com.jinzhu.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.pojo.GoodsSkusCard;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface GoodsSkusCardMapper extends BaseMapper<GoodsSkusCard> {
    // 分页查询商品规格卡
    Page<GoodsSkusCard> selectGoodsSkusCardPage(Page<GoodsSkusCard> page, Map<String, Object> params);

    // 批量修改规格卡排序
    int updateSortBatch(List<Long> ids, List<Integer> sorts);

    // 根据规格卡名称查询（模糊查询）
    List<GoodsSkusCard> selectByNameLike(String name);

    // 查询所有规格卡（按排序升序）
    List<GoodsSkusCard> selectAllOrderBySort();
}
