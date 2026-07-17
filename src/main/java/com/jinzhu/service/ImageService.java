package com.jinzhu.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.jinzhu.pojo.Image;

import java.util.List;

/**
 * 图片Service接口
 */
public interface ImageService extends IService<Image> {
    /**
     * 按分类ID分页查询图片
     */
    Page<Image> getImageList(Long classId, Integer pageNum);

    /**
     * 修改图片名称
     */
    boolean updateImageName(Long id, String name);

    /**
     * 批量删除图片
     */
    boolean deleteBatchImages(List<Long> ids);
}