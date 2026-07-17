package com.jinzhu.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.jinzhu.dao.ImageMapper;
import com.jinzhu.pojo.Image;
import com.jinzhu.service.ImageService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.*;

@RestController
@RequestMapping("/api/admin")
public class ImageController {

    private static final Logger log = LoggerFactory.getLogger(ImageController.class);

    @Autowired
    private ImageService imageService;

    @Autowired
    private ImageMapper imageMapper;

    /**
     * 按分类ID分页查询图片列表
     */
    @GetMapping("/image_class/{id}/image/{page}")
    public Map<String, Object> getImageList(
            @PathVariable("id") Long classId,
            @PathVariable("page") Integer pageNum) {

        Map<String, Object> result = new HashMap<>();

        try {
            if (pageNum == null || pageNum < 1) {
                pageNum = 1;
            }

            com.baomidou.mybatisplus.extension.plugins.pagination.Page<Image> pageParam =
                    new com.baomidou.mybatisplus.extension.plugins.pagination.Page<>(pageNum, 10);

            IPage<Image> imagePage = imageMapper.selectByClassId(pageParam, classId);

            List<Image> records = imagePage.getRecords();
            if (records == null) {
                records = new ArrayList<>();
            }

            result.put("code", 200);
            result.put("message", "success");

            Map<String, Object> data = new HashMap<>();
            data.put("list", records);
            data.put("totalCount", imagePage.getTotal());
            data.put("page", imagePage.getCurrent());
            data.put("size", imagePage.getSize());
            result.put("data", data);

            result.put("list", records);
            result.put("totalCount", imagePage.getTotal());
            result.put("page", imagePage.getCurrent());
            result.put("size", imagePage.getSize());

        } catch (Exception e) {
            log.error("查询图片列表失败", e);
            result.put("code", 500);
            result.put("message", "查询失败：" + e.getMessage());

            Map<String, Object> data = new HashMap<>();
            data.put("list", new ArrayList<>());
            data.put("totalCount", 0);
            data.put("page", pageNum != null && pageNum > 0 ? pageNum : 1);
            data.put("size", 10);
            result.put("data", data);

            result.put("list", new ArrayList<>());
            result.put("totalCount", 0);
            result.put("page", pageNum != null && pageNum > 0 ? pageNum : 1);
            result.put("size", 10);
        }

        return result;
    }

    /**
     * 修改图片名称
     */
    @PostMapping("/image/{id}")
    public Map<String, Object> updateImage(
            @PathVariable("id") Long id,
            @RequestBody Map<String, String> params) {

        Map<String, Object> result = new HashMap<>();
        try {
            String name = params.get("name");
            boolean success = imageService.updateImageName(id, name);

            result.put("code", success ? 200 : 500);
            result.put("message", success ? "修改成功" : "修改失败");
            result.put("success", success);
        } catch (Exception e) {
            log.error("修改图片名称失败", e);
            result.put("code", 500);
            result.put("message", "修改失败：" + e.getMessage());
            result.put("success", false);
        }
        return result;
    }

    /**
     * 批量删除图片
     */
    @PostMapping("/image/delete_all")
    public Map<String, Object> deleteImage(@RequestBody Map<String, List<Long>> params) {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Long> ids = params.get("ids");
            if (ids == null || ids.isEmpty()) {
                result.put("code", 400);
                result.put("message", "删除ID列表不能为空");
                result.put("success", false);
                return result;
            }
            boolean success = imageService.deleteBatchImages(ids);
            result.put("code", success ? 200 : 500);
            result.put("message", success ? "删除成功" : "删除失败");
            result.put("success", success);
        } catch (Exception e) {
            log.error("删除图片失败", e);
            result.put("code", 500);
            result.put("message", "删除失败：" + e.getMessage());
            result.put("success", false);
        }
        return result;
    }

    /**
     * 图片上传
     */
    @PostMapping("/image/upload")
    public Map<String, Object> uploadImage(
            @RequestParam(value = "file", required = false) MultipartFile file,
            @RequestParam(value = "classId", required = false) Long classId,
            @RequestParam(value = "image_class_id", required = false) Long imageClassId) {

        Map<String, Object> result = new HashMap<>();
        try {
            if (file == null || file.isEmpty()) {
                result.put("code", 400);
                result.put("message", "文件不能为空");
                result.put("success", false);
                return result;
            }

            // 兼容两种参数名称
            Long finalClassId = classId != null ? classId : imageClassId;
            if (finalClassId == null) {
                result.put("code", 400);
                result.put("message", "分类ID不能为空");
                result.put("success", false);
                return result;
            }

            String fileName = file.getOriginalFilename();
            String imageUrl = "/uploads/" + System.currentTimeMillis() + "_" + fileName;

            Image image = new Image();
            image.setClassId(finalClassId);
            image.setName(fileName);
            image.setUrl(imageUrl);
            image.setSize(file.getSize());
            image.setFileType(file.getContentType());

            boolean success = imageService.save(image);

            result.put("code", success ? 200 : 500);
            result.put("message", success ? "上传成功" : "上传失败");
            result.put("success", success);
            result.put("url", imageUrl);
            result.put("data", imageUrl);
        } catch (Exception e) {
            log.error("上传图片失败", e);
            result.put("code", 500);
            result.put("message", "上传失败：" + e.getMessage());
            result.put("success", false);
        }
        return result;
    }
}
