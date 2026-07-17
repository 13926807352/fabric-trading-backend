package com.jinzhu.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.pojo.Goods;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface GoodsMapper extends BaseMapper<Goods> {
    // 分页查询商品（支持多条件筛选）
    IPage<Goods> selectGoodsPage(Page<Goods> page, @Param("params") Map<String, Object> params);

    // 批量修改商品状态
    int updateStatusBatch(@Param("ids") List<Long> ids, @Param("status") Integer status);
}