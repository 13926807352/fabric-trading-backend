package com.jinzhu.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jinzhu.dao.CategoryMapper;
import com.jinzhu.pojo.Category;
import com.jinzhu.service.CategoryService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoryServiceImpl extends ServiceImpl<CategoryMapper, Category> implements CategoryService {

    @Override
    public List<Category> getCategoryList() {
        LambdaQueryWrapper<Category> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Category::getStatus, 1)
                .ne(Category::getName, "0")
                .isNotNull(Category::getName)
                .orderByAsc(Category::getSort);
        return list(wrapper);
    }

    @Override
    public boolean createCategory(Category category) {
        return save(category);
    }

    @Override
    public boolean updateCategory(Long id, Category category) {
        category.setId(id);
        return updateById(category);
    }

    @Override
    public boolean updateCategoryStatus(Long id, Integer status) {
        Category category = new Category();
        category.setId(id);
        category.setStatus(status);
        return updateById(category);
    }

    @Override
    public boolean deleteCategory(Long id) {
        return removeById(id);
    }
}