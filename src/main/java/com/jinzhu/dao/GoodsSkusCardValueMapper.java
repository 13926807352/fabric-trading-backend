package com.jinzhu.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.pojo.GoodsSkusCardValue;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface GoodsSkusCardValueMapper extends BaseMapper<GoodsSkusCardValue> {
    // 分页查询商品规格值
    Page<GoodsSkusCardValue> selectGoodsSkusCardValuePage(Page<GoodsSkusCardValue> page, Map<String, Object> params);

    // 批量修改规格值排序
    int updateSortBatch(List<Long> ids, List<Integer> sorts);

    // 根据规格卡ID删除规格值
    int deleteByCardId(Long cardId);

    // 根据规格卡ID查询规格值（按排序升序）
    List<GoodsSkusCardValue> selectByCardId(Long cardId);

    // 根据规格值查询所属规格卡ID
    Long selectCardIdByValue(String value);
}
