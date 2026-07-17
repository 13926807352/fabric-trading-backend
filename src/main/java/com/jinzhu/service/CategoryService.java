package com.jinzhu.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jinzhu.pojo.Category;
import java.util.List;

public interface CategoryService extends IService<Category> {
    List<Category> getCategoryList();
    boolean createCategory(Category category);
    boolean updateCategory(Long id, Category category);
    boolean updateCategoryStatus(Long id, Integer status);
    boolean deleteCategory(Long id);
}