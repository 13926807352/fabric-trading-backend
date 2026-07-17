package com.jinzhu.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.pojo.Image;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 图片Mapper接口
 */
public interface ImageMapper extends BaseMapper<Image> {
    /**
     * 按分类ID分页查询图片
     */
    Page<Image> selectByClassId(Page<Image> page, @Param("classId") Long classId);

    /**
     * 批量删除图片
     */
    int deleteBatchIds(@Param("ids") List<Long> ids);
}