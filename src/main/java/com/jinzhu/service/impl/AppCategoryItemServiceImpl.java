package com.jinzhu.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jinzhu.dao.AppCategoryItemMapper;
import com.jinzhu.pojo.AppCategoryItem;
import com.jinzhu.service.AppCategoryItemService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AppCategoryItemServiceImpl extends ServiceImpl<AppCategoryItemMapper, AppCategoryItem>
        implements AppCategoryItemService {

    @Override
    public List<AppCategoryItem> getCategoryGoods(Long categoryId) {
        LambdaQueryWrapper<AppCategoryItem> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(AppCategoryItem::getCategoryId, categoryId);
        return list(wrapper);
    }

    @Override
    public boolean deleteCategoryGoods(Long id) {
        return removeById(id);
    }

    @Override
    public boolean connectCategoryGoods(AppCategoryItem item) {
        return save(item);
    }
}