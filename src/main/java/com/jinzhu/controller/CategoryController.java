package com.jinzhu.controller;

import com.jinzhu.pojo.Category;
import com.jinzhu.pojo.AppCategoryItem;
import com.jinzhu.service.CategoryService;
import com.jinzhu.service.AppCategoryItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private AppCategoryItemService appCategoryItemService;

    /**
     * 获取分类列表
     */
    @GetMapping("/category")
    public List<Category> getCategoryList() {
        try {
            List<Category> list = categoryService.getCategoryList();
            if (list == null) {
                return new ArrayList<>();
            }
            list.removeIf(cat -> cat.getName() == null || cat.getName().trim().isEmpty() || "0".equals(cat.getName()));
            return list;
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // 2. 新增分类
    @PostMapping("/category")
    public Map<String, Object> createCategory(@RequestBody Category category) {
        boolean success = categoryService.createCategory(category);
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("data", success);
        return result;
    }

    // 3. 修改分类
    @PostMapping("/category/{id}")
    public Map<String, Object> updateCategory(@PathVariable Long id, @RequestBody Category category) {
        boolean success = categoryService.updateCategory(id, category);
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("data", success);
        return result;
    }

    // 4. 修改状态
    @PostMapping("/category/{id}/update_status")
    public Map<String, Object> updateCategoryStatus(@PathVariable Long id, @RequestBody Map<String, Integer> map) {
        boolean success = categoryService.updateCategoryStatus(id, map.get("status"));
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("data", success);
        return result;
    }

    // 5. 删除分类
    @PostMapping("/category/{id}/delete")
    public Map<String, Object> deleteCategory(@PathVariable Long id) {
        boolean success = categoryService.deleteCategory(id);
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("data", success);
        return result;
    }

    // ==================== 分类关联商品 ====================
    // 6. 获取分类下的商品
    @GetMapping("/app_category_item/list")
    public List<AppCategoryItem> getCategoryGoods(@RequestParam Long category_id) {
        try {
            List<AppCategoryItem> data = appCategoryItemService.getCategoryGoods(category_id);
            return data != null ? data : new ArrayList<>();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // 7. 删除分类商品关联
    @PostMapping("/app_category_item/{id}/delete")
    public Map<String, Object> deleteCategoryGoods(@PathVariable Long id) {
        boolean success = appCategoryItemService.deleteCategoryGoods(id);
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("data", success);
        return result;
    }

    // 8. 关联商品到分类
    @PostMapping("/app_category_item")
    public Map<String, Object> connectCategoryGoods(@RequestBody AppCategoryItem item) {
        boolean success = appCategoryItemService.connectCategoryGoods(item);
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("data", success);
        return result;
    }
}
