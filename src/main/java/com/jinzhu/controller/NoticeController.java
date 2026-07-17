package com.jinzhu.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.pojo.Notice;
import com.jinzhu.service.NoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * 通知管理控制器（对接前端/admin/notice接口）
 */
@RestController
@RequestMapping("/api/admin/notice")
public class NoticeController {

    @Autowired
    private NoticeService noticeService;

    /**
     * 分页查询通知列表
     * 前端接口：GET /admin/notice/{page}
     */
    @GetMapping("/{page}")
    public Map<String, Object> getNoticeList(@PathVariable Integer page,
                                             @RequestParam(required = false) Map<String, Object> params) {
        if (params == null) {
            params = new HashMap<>();
        }

        Page<Notice> pageParam = new Page<>(page, 10);
        IPage<Notice> resultPage = noticeService.page(pageParam, null);

        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "success");

        Map<String, Object> data = new HashMap<>();
        data.put("list", resultPage.getRecords() != null ? resultPage.getRecords() : Collections.emptyList());
        data.put("count", resultPage.getTotal());
        data.put("page", resultPage.getCurrent());
        data.put("size", resultPage.getSize());

        result.put("data", data);
        return result;
    }

    /**
     * 创建通知
     * 前端接口：POST /admin/notice
     */
    @PostMapping
    public ResponseEntity<Boolean> createNotice(@RequestBody Notice notice) {
        boolean success = noticeService.createNotice(notice);
        return ResponseEntity.ok(success);
    }

    /**
     * 更新通知
     * 前端接口：POST /admin/notice/{id}
     */
    @PostMapping("/{id}")
    public ResponseEntity<Boolean> updateNotice(@PathVariable Long id, @RequestBody Notice notice) {
        boolean success = noticeService.updateNotice(id, notice);
        return ResponseEntity.ok(success);
    }

    /**
     * 删除通知
     * 前端接口：POST /admin/notice/{id}/delete
     */
    @PostMapping("/{id}/delete")
    public ResponseEntity<Boolean> deleteNotice(@PathVariable Long id) {
        boolean success = noticeService.deleteNotice(id);
        return ResponseEntity.ok(success);
    }
}