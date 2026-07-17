package com.jinzhu.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.pojo.GoodsComment;
import org.apache.ibatis.annotations.Param;

/**
 * 商品评论Mapper接口
 */
public interface GoodsCommentMapper extends BaseMapper<GoodsComment> {

    /**
     * 分页查询商品评论（支持多条件筛选）
     * @param page 分页参数
     * @param goodsComment 筛选条件
     * @return 分页结果
     */
    IPage<GoodsComment> selectCommentPage(Page<GoodsComment> page, @Param("comment") GoodsComment goodsComment);
}