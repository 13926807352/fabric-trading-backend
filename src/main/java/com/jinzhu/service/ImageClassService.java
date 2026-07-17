package com.jinzhu.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jinzhu.pojo.ImageClass;
import java.util.List;

/**
 * 图片分类Service接口
 * 融合MyBatis-Plus IService与原有业务方法，复用通用CRUD并保留自定义逻辑
 */
public interface ImageClassService extends IService<ImageClass> {

    /**
     * 分页查询图片分类列表（自定义分页逻辑）
     * @param page 页码（前端传参，从1开始）
     * @return 分类列表
     */
    List<ImageClass> getImageClassList(Integer page);

    /**
     * 创建图片分类（可复用IService的save方法，保留自定义创建逻辑时使用）
     * @param imageClass 分类对象
     * @return 是否创建成功
     */
    boolean createImageClass(ImageClass imageClass);

    /**
     * 更新图片分类（可复用IService的updateById方法，保留自定义更新逻辑时使用）
     * @param id 分类ID
     * @param imageClass 分类对象
     * @return 是否更新成功
     */
    boolean updateImageClass(Long id, ImageClass imageClass);

    /**
     * 删除图片分类（可复用IService的removeById方法，保留自定义删除逻辑时使用）
     * @param id 分类ID
     * @return 是否删除成功
     */
    boolean deleteImageClass(Long id);
}