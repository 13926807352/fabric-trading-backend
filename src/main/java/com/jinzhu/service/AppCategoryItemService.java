package com.jinzhu.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jinzhu.pojo.AppCategoryItem;
import java.util.List;

public interface AppCategoryItemService extends IService<AppCategoryItem> {
    List<AppCategoryItem> getCategoryGoods(Long categoryId);
    boolean deleteCategoryGoods(Long id);
    boolean connectCategoryGoods(AppCategoryItem item);
}