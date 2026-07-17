package com.jinzhu.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.pojo.Coupon;
import com.jinzhu.service.CouponService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 优惠券控制器（与前端接口一一对应）
 */
@RestController
@RequestMapping("/api/admin/coupon")
public class CouponController {

    private static final Logger log = LoggerFactory.getLogger(CouponController.class);

    @Autowired
    private CouponService couponService;

    /**
     * 分页查询优惠券列表
     * 前端接口：GET /admin/coupon/{page}
     */
    @GetMapping("/{page}")
    public Map<String, Object> getCouponList(@PathVariable Integer page,
                                             @RequestParam(required = false) Map<String, Object> params) {
        Map<String, Object> result = new HashMap<>();
        try {
            if (page == null || page < 1) {
                page = 1;
            }
            if (params == null) {
                params = new HashMap<>();
            }

            Page<Coupon> pageParam = new Page<>(page, 10);
            IPage<Coupon> resultPage = couponService.getCouponListPage(pageParam, params);

            List<Coupon> records = resultPage.getRecords() != null ? resultPage.getRecords() : new ArrayList<>();

            // 标准响应格式
            result.put("code", 200);
            result.put("message", "success");

            // data 对象内的数据
            Map<String, Object> data = new HashMap<>();
            data.put("list", records);
            data.put("count", resultPage.getTotal());
            data.put("totalCount", resultPage.getTotal());
            data.put("page", resultPage.getCurrent());
            data.put("size", resultPage.getSize());
            result.put("data", data);

            // 同时在根级别提供数据，兼容前端直接访问
            result.put("list", records);
            result.put("count", resultPage.getTotal());
            result.put("totalCount", resultPage.getTotal());
            result.put("page", resultPage.getCurrent());
            result.put("size", resultPage.getSize());

        } catch (Exception e) {
            log.error("查询优惠券列表失败", e);
            result.put("code", 500);
            result.put("message", "查询失败：" + e.getMessage());

            Map<String, Object> data = new HashMap<>();
            data.put("list", new ArrayList<>());
            data.put("count", 0);
            data.put("totalCount", 0);
            data.put("page", page != null && page > 0 ? page : 1);
            data.put("size", 10);
            result.put("data", data);

            result.put("list", new ArrayList<>());
            result.put("count", 0);
            result.put("totalCount", 0);
            result.put("page", page != null && page > 0 ? page : 1);
            result.put("size", 10);
        }

        return result;
    }

    /**
     * 创建优惠券
     * 前端接口：POST /admin/coupon
     */
    @PostMapping
    public Map<String, Object> createCoupon(@RequestBody Coupon coupon) {
        Map<String, Object> result = new HashMap<>();
        try {
            boolean success = couponService.createCoupon(coupon);
            result.put("code", success ? 200 : 500);
            result.put("message", success ? "创建成功" : "创建失败");
            result.put("success", success);
        } catch (Exception e) {
            log.error("创建优惠券失败", e);
            result.put("code", 500);
            result.put("message", "创建失败：" + e.getMessage());
            result.put("success", false);
        }
        return result;
    }

    /**
     * 更新优惠券
     * 前端接口：POST /admin/coupon/{id}
     */
    @PostMapping("/{id}")
    public Map<String, Object> updateCoupon(@PathVariable Long id, @RequestBody Coupon coupon) {
        Map<String, Object> result = new HashMap<>();
        try {
            boolean success = couponService.updateCoupon(id, coupon);
            result.put("code", success ? 200 : 500);
            result.put("message", success ? "更新成功" : "更新失败");
            result.put("success", success);
        } catch (Exception e) {
            log.error("更新优惠券失败", e);
            result.put("code", 500);
            result.put("message", "更新失败：" + e.getMessage());
            result.put("success", false);
        }
        return result;
    }

    /**
     * 删除优惠券
     * 前端接口：POST /admin/coupon/{id}/delete
     */
    @PostMapping("/{id}/delete")
    public Map<String, Object> deleteCoupon(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            boolean success = couponService.deleteCoupon(id);
            result.put("code", success ? 200 : 500);
            result.put("message", success ? "删除成功" : "删除失败");
            result.put("success", success);
        } catch (Exception e) {
            log.error("删除优惠券失败", e);
            result.put("code", 500);
            result.put("message", "删除失败：" + e.getMessage());
            result.put("success", false);
        }
        return result;
    }

    /**
     * 更新优惠券状态（禁用）
     * 前端接口：POST /admin/coupon/{id}/update_status
     */
    @PostMapping("/{id}/update_status")
    public Map<String, Object> updateCouponStatus(@PathVariable Long id, @RequestBody Map<String, Integer> params) {
        Map<String, Object> result = new HashMap<>();
        try {
            Integer status = params.get("status");
            boolean success = couponService.updateCouponStatus(id, status);
            result.put("code", success ? 200 : 500);
            result.put("message", success ? "更新成功" : "更新失败");
            result.put("success", success);
        } catch (Exception e) {
            log.error("更新优惠券状态失败", e);
            result.put("code", 500);
            result.put("message", "更新失败：" + e.getMessage());
            result.put("success", false);
        }
        return result;
    }
}
