package com.jinzhu.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jinzhu.dao.ImageClassMapper;
import com.jinzhu.pojo.ImageClass;
import com.jinzhu.service.ImageClassService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.List;

/**
 * 图片分类Service实现类
 */
@Service
public class ImageClassServiceImpl extends ServiceImpl<ImageClassMapper, ImageClass> implements ImageClassService {
    // 每页默认条数
    private static final Integer PAGE_SIZE = 10;

    @Autowired
    private ImageClassMapper imageClassMapper;

    @Override
    public List<ImageClass> getImageClassList(Integer page) {
        // 计算分页偏移量（页码从1开始）
        Integer offset = (page - 1) * PAGE_SIZE;
        return imageClassMapper.selectByPage(offset, PAGE_SIZE);
    }

    @Override
    public boolean createImageClass(ImageClass imageClass) {
        if (ObjectUtils.isEmpty(imageClass.getName())) {
            throw new IllegalArgumentException("分类名称不能为空");
        }
        int rows = imageClassMapper.insert(imageClass);
        return rows > 0;
    }

    @Override
    public boolean updateImageClass(Long id, ImageClass imageClass) {
        if (ObjectUtils.isEmpty(id) || ObjectUtils.isEmpty(imageClass.getName())) {
            throw new IllegalArgumentException("ID或分类名称不能为空");
        }
        // 校验分类是否存在且未删除
        ImageClass existClass = imageClassMapper.selectById(id);
        if (ObjectUtils.isEmpty(existClass)) {
            throw new RuntimeException("图片分类不存在或已删除");
        }
        imageClass.setId(id); // 确保ID一致
        int rows = imageClassMapper.updateById(imageClass);
        return rows > 0;
    }

    @Override
    public boolean deleteImageClass(Long id) {
        if (ObjectUtils.isEmpty(id)) {
            throw new IllegalArgumentException("分类ID不能为空");
        }
        // 校验分类是否存在且未删除
        ImageClass existClass = imageClassMapper.selectById(id);
        if (ObjectUtils.isEmpty(existClass)) {
            throw new RuntimeException("图片分类不存在或已删除");
        }
        int rows = imageClassMapper.deleteById(id);
        return rows > 0;
    }
}