package com.jinzhu.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jinzhu.dao.ImageMapper;
import com.jinzhu.pojo.Image;
import com.jinzhu.service.ImageService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 图片Service实现类
 */
@Service
public class ImageServiceImpl extends ServiceImpl<ImageMapper, Image> implements ImageService {

    /**
     * 按分类ID分页查询图片
     */
    @Override
    public Page<Image> getImageList(Long classId, Integer pageNum) {
        Page<Image> page = new Page<>(pageNum, 10); // 每页10条，可配置化
        return baseMapper.selectByClassId(page, classId);
    }

    /**
     * 修改图片名称
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateImageName(Long id, String name) {
        Image image = new Image();
        image.setId(id);
        image.setName(name);
        return updateById(image);
    }

    /**
     * 批量删除图片
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteBatchImages(List<Long> ids) {
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}