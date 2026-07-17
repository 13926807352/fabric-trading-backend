package com.jinzhu.dao;

import com.jinzhu.pojo.ImageClass;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 图片分类Mapper接口
 */
@Mapper
public interface ImageClassMapper extends BaseMapper<ImageClass>{
    /**
     * 分页查询图片分类列表
     * @param offset 页码（前端传参，需计算偏移量）
     * @param pageSize 每页条数（默认10）
     * @return 分类列表
     */
    List<ImageClass> selectByPage(@Param("offset") Integer offset, @Param("pageSize") Integer pageSize);

    /**
     * 新增图片分类
     * @param imageClass 分类对象
     * @return 影响行数
     */
    int insert(ImageClass imageClass);

    /**
     * 根据ID更新图片分类
     * @param imageClass 分类对象
     * @return 影响行数
     */
    int updateById(ImageClass imageClass);

    /**
     * 根据ID逻辑删除图片分类（更新is_deleted=1）
     * @param id 分类ID
     * @return 影响行数
     */
    int deleteById(@Param("id") Long id);

    /**
     * 根据ID查询分类（未删除）
     * @param id 分类ID
     * @return 分类对象
     */
    ImageClass selectById(@Param("id") Long id);
}