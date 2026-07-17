package com.jinzhu.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.jinzhu.dao.OrderItemMapper;
import com.jinzhu.dto.RefundOrderDTO;
import com.jinzhu.pojo.Goods;
import com.jinzhu.pojo.GoodsSkus;
import com.jinzhu.pojo.Order;
import com.jinzhu.pojo.OrderItem;
import com.jinzhu.pojo.OrderShip;
import com.jinzhu.service.OrderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin/order")
public class OrderController {
    private static final Logger log = LoggerFactory.getLogger(OrderController.class);

    @Autowired
    private OrderService orderService;

    @Autowired
    private OrderItemMapper orderItemMapper;

    // ... existing code ...
    @GetMapping("/{page}")
    public Map<String, Object> getOrderList(
            @PathVariable Integer page,
            @RequestParam(required = false) String tab,
            @RequestParam(required = false) Map<String, Object> params) {

        Map<String, Object> result = new HashMap<>();

        try {
            if (page == null || page < 1) {
                page = 1;
            }
            if (params == null) {
                params = new HashMap<>();
            }
            if (tab != null && !tab.isEmpty()) {
                params.put("tab", tab);
            }

            // 修复：根据 Service 接口定义，传入 page, size, params
            // 注意：Service 接口定义的 page 是 Long 类型
            com.baomidou.mybatisplus.core.metadata.IPage<Order> orderPage = orderService.getOrderList((long) page, 10L, params);

            List<Order> records = orderPage.getRecords() != null ? orderPage.getRecords() : new ArrayList<>();

            result.put("code", 200);
            result.put("message", "success");

            // 关键修复：根级别字段名必须与前端期望一致
            result.put("list", records);          // 前端 res.list
            result.put("totalCount", orderPage.getTotal()); // 前端 res.totalCount
            result.put("page", orderPage.getCurrent());
            result.put("size", orderPage.getSize());

            // 同时保留 data 对象供其他可能的用法
            Map<String, Object> data = new HashMap<>();
            data.put("list", records);
            data.put("totalCount", orderPage.getTotal());
            data.put("page", orderPage.getCurrent());
            data.put("size", orderPage.getSize());
            result.put("data", data);

        } catch (Exception e) {
            log.error("查询订单列表失败", e);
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



    private String getShipStatusStr(Integer shipStatus) {
        if (shipStatus == null) return "unship";
        switch (shipStatus) {
            case 0: return "unship";
            case 1: return "shiped";
            case 2: return "received";
            default: return "unknown";
        }
    }

    @PostMapping("/delete_all")
    public Map<String, Object> deleteOrder(@RequestBody Map<String, List<Long>> params) {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Long> ids = params.get("ids");
            if (ids == null || ids.isEmpty()) {
                result.put("code", 400);
                result.put("message", "删除ID列表不能为空");
                result.put("success", false);
                return result;
            }
            boolean success = orderService.deleteOrder(ids);
            result.put("code", success ? 200 : 500);
            result.put("message", success ? "删除成功" : "删除失败");
            result.put("success", success);
        } catch (Exception e) {
            log.error("删除订单失败", e);
            result.put("code", 500);
            result.put("message", "删除失败：" + e.getMessage());
            result.put("success", false);
        }
        return result;
    }

    @PostMapping("/excelexport")
    public void exportOrder(@RequestParam Map<String, Object> params, HttpServletResponse response) {
        if (params == null) params = new HashMap<>();
        orderService.exportOrder(params, response);
    }

    @GetMapping("/{id}/get_ship_info")
    public Map<String, Object> getShipInfo(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            if (id == null || id < 1) {
                result.put("code", 400);
                result.put("message", "订单ID无效");
                result.put("data", null);
                return result;
            }
            OrderShip shipInfo = orderService.getShipInfo(id);
            result.put("code", 200);
            result.put("message", "success");
            result.put("data", shipInfo);
        } catch (Exception e) {
            log.error("获取物流信息失败", e);
            result.put("code", 500);
            result.put("message", "获取物流信息失败：" + e.getMessage());
            result.put("data", null);
        }
        return result;
    }

    @PostMapping("/{id}/handle_refund")
    public Map<String, Object> refundOrder(@PathVariable Long id, @RequestBody RefundOrderDTO dto) {
        Map<String, Object> result = new HashMap<>();
        try {
            if (id == null || id < 1) {
                result.put("code", 400);
                result.put("message", "订单ID无效");
                result.put("success", false);
                return result;
            }
            boolean success = orderService.refundOrder(id, dto);
            result.put("code", success ? 200 : 500);
            result.put("message", success ? "退款处理成功" : "退款处理失败");
            result.put("success", success);
        } catch (Exception e) {
            log.error("处理退款失败", e);
            result.put("code", 500);
            result.put("message", "退款处理失败：" + e.getMessage());
            result.put("success", false);
        }
        return result;
    }
}
