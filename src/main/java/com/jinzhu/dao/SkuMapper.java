package com.jinzhu.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.pojo.Sku;
import org.apache.ibatis.annotations.Param;

public interface SkuMapper extends BaseMapper<Sku> {
    /**
     * 分页查询规格列表（兼容前端分页接口）
     * @param page 分页参数
     * @return 分页规格列表
     */
    IPage<Sku> selectSkuPage(Page<Sku> page);

    /**
     * 批量删除规格
     * @param ids 规格ID集合
     * @return 影响行数
     */
    int deleteBatchIds(@Param("ids") Long[] ids);
}