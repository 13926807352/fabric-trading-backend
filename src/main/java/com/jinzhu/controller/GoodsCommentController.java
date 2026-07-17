package com.jinzhu.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.jinzhu.pojo.GoodsComment;
import com.jinzhu.service.GoodsCommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * 商品评论控制器（对应前端接口）
 */
@RestController
@RequestMapping("/api/admin/goods_comment")
public class GoodsCommentController {

    @Autowired
    private GoodsCommentService goodsCommentService;

        /**
     * 分页查询商品评论列表
     * 前端接口：GET /admin/goods_comment/{page}{query}
     * @param page 页码
     * @param params 筛选参数（拼接在URL的查询字符串）
     * @return 分页结果
     */
    @GetMapping("/{page}")
    public Map<String, Object> getGoodsCommentList(@PathVariable Integer page,
                                                   @RequestParam(required = false) Map<String, Object> params) {
        if (params == null) {
            params = new HashMap<>();
        }

        IPage<GoodsComment> resultPage = goodsCommentService.getCommentList(page, params);

        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "success");

        Map<String, Object> data = new HashMap<>();
        data.put("list", resultPage.getRecords() != null ? resultPage.getRecords() : Collections.emptyList());
        data.put("count", resultPage.getTotal());
        data.put("page", resultPage.getCurrent());
        data.put("size", resultPage.getSize());

        result.put("data", data);

        // 核心修复：同时在根级别提供数据字段，兼容前端拦截器已提取 data 的情况
        result.put("list", resultPage.getRecords() != null ? resultPage.getRecords() : Collections.emptyList());
        result.put("count", resultPage.getTotal());
        result.put("page", resultPage.getCurrent());
        result.put("size", resultPage.getSize());

        return result;
    }
// ... existing code ...



    /**
     * 更新评论状态
     * 前端接口：POST /admin/goods_comment/{id}/update_status
     * @param id 评论ID
     * @param params 包含status的参数
     * @return 操作结果
     */
    @PostMapping("/{id}/update_status")
    public boolean updateGoodsCommentStatus(@PathVariable Long id,
                                            @RequestBody Map<String, Object> params) {
        Integer status = Integer.valueOf(params.get("status").toString());
        return goodsCommentService.updateCommentStatus(id, status);
    }

    /**
     * 审核商品评论
     * 前端接口：POST /admin/goods_comment/review/{id}
     * @param id 评论ID
     * @param data 审核数据（含status、reviewContent等）
     * @return 操作结果
     */
    @PostMapping("/review/{id}")
    public boolean reviewGoodsComment(@PathVariable Long id,
                                      @RequestBody Map<String, Object> data) {
        return goodsCommentService.reviewComment(id, data);
    }
}