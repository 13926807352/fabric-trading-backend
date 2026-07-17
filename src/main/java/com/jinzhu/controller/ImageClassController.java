package com.jinzhu.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.pojo.ImageClass;
import com.jinzhu.service.ImageClassService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * 图片分类Controller（对应前端接口）
 */
@RestController
@RequestMapping("/api/admin/image_class")
public class ImageClassController {

    @Autowired
    private ImageClassService imageClassService;

    /**
     * 分页查询图片分类列表
     * 前端接口：GET /admin/image_class/{page}
     */
    // ... existing code ...
    @GetMapping("/{page}")
    public Map<String, Object> getImageclassList(@PathVariable Integer page,
                                                 @RequestParam(required = false) Map<String, Object> params) {
        Map<String, Object> result = new HashMap<>();

        try {
            if (params == null) {
                params = new HashMap<>();
            }

            Page<ImageClass> pageParam = new Page<>(page, 10);
            IPage<ImageClass> resultPage = imageClassService.page(pageParam, null);

            List<ImageClass> records = resultPage.getRecords();
            if (records == null) {
                records = new ArrayList<>();
            }

            result.put("code", 200);
            result.put("message", "success");

            Map<String, Object> data = new HashMap<>();
            data.put("list", records);
            data.put("totalCount", resultPage.getTotal());
            data.put("page", resultPage.getCurrent());
            data.put("size", resultPage.getSize());
            result.put("data", data);

            result.put("list", records);
            result.put("totalCount", resultPage.getTotal());
            result.put("page", resultPage.getCurrent());
            result.put("size", resultPage.getSize());

        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "查询失败：" + e.getMessage());
            result.put("list", new ArrayList<>());
            result.put("totalCount", 0);
            result.put("page", page != null && page > 0 ? page : 1);
            result.put("size", 10);
        }

        return result;
    }
// ... existing code ...


    /**
     * 创建图片分类
     * 前端接口：POST /admin/image_class
     */
    @PostMapping
    public ResponseEntity<Boolean> createImageClass(@RequestBody ImageClass imageClass) {
        boolean result = imageClassService.createImageClass(imageClass);
        return ResponseEntity.ok(result);
    }

    /**
     * 更新图片分类
     * 前端接口：POST /admin/image_class/{id}
     */
    @PostMapping("/{id}")
    public ResponseEntity<Boolean> updateImageClass(@PathVariable Long id, @RequestBody ImageClass imageClass) {
        boolean result = imageClassService.updateImageClass(id, imageClass);
        return ResponseEntity.ok(result);
    }

    /**
     * 删除图片分类
     * 前端接口：POST /admin/image_class/{id}/delete
     */
    @PostMapping("/{id}/delete")
    public ResponseEntity<Boolean> deleteImageClass(@PathVariable Long id) {
        boolean result = imageClassService.deleteImageClass(id);
        return ResponseEntity.ok(result);
    }
}