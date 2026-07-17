package com.jinzhu.controller;

import com.jinzhu.pojo.Statistics1;
import com.jinzhu.pojo.Statistics2;
import com.jinzhu.pojo.Statistics3;
import com.jinzhu.service.StatisticsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin")
public class StatisticsController {

    @Resource
    private StatisticsService statisticsService;

    /**
     * 获取统计1 - 返回 panels 格式
     * 前端期望：{code: 200, panels: [{title, value, unit, ...}, ...]}
     */
    @GetMapping("/statistics1")
    public Map<String, Object> getStatistics1() {
        Statistics1 stats = statisticsService.getStatistics1();

        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);

        List<Map<String, Object>> panels = new ArrayList<>();

        if (stats != null) {
            Map<String, Object> p1 = new HashMap<>();
            p1.put("title", "订单总数");
            p1.put("value", stats.getTotalOrder() != null ? stats.getTotalOrder() : 0);
            p1.put("unit", "单");
            p1.put("unitColor", "success");
            p1.put("subTitle", "今日订单");
            p1.put("subValue", stats.getTodayOrder() != null ? stats.getTodayOrder() : 0);
            panels.add(p1);

            Map<String, Object> p2 = new HashMap<>();
            p2.put("title", "用户总数");
            p2.put("value", stats.getTotalUser() != null ? stats.getTotalUser() : 0);
            p2.put("unit", "人");
            p2.put("unitColor", "primary");
            p2.put("subTitle", "今日用户");
            p2.put("subValue", stats.getTodayUser() != null ? stats.getTodayUser() : 0);
            panels.add(p2);

            Map<String, Object> p3 = new HashMap<>();
            p3.put("title", "商品总数");
            p3.put("value", stats.getTotalGoods() != null ? stats.getTotalGoods() : 0);
            p3.put("unit", "件");
            p3.put("unitColor", "warning");
            p3.put("subTitle", "上架商品");
            p3.put("subValue", stats.getTodayGoods() != null ? stats.getTodayGoods() : 0);
            panels.add(p3);

            Map<String, Object> p4 = new HashMap<>();
            p4.put("title", "总销售额");
            p4.put("value", stats.getTotalSales() != null ? stats.getTotalSales().intValue() : 0);
            p4.put("unit", "元");
            p4.put("unitColor", "danger");
            p4.put("subTitle", "今日销售");
            p4.put("subValue", stats.getTodaySales() != null ? stats.getTodaySales().intValue() : 0);
            panels.add(p4);
        }

        result.put("panels", panels);
        return result;
    }

    // ... existing code ...

    @GetMapping("/statistics2")
    public Map<String, Object> getStatistics2() {
        List<Statistics2> statsList = statisticsService.getStatistics2();

        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);

        List<Map<String, Object>> goods = new ArrayList<>();
        List<Map<String, Object>> order = new ArrayList<>();

        if (statsList != null && !statsList.isEmpty()) {
            List<Statistics2> recentStats = statsList.stream()
                    .limit(6)
                    .collect(Collectors.toList());

            for (Statistics2 stat : recentStats) {
                Map<String, Object> orderItem = new HashMap<>();
                orderItem.put("value", stat.getOrderCount() != null ? stat.getOrderCount() : 0);
                orderItem.put("label", stat.getDate());
                order.add(orderItem);
            }
        }

        Map<String, Object> g1 = new HashMap<>();
        g1.put("value", 12);
        g1.put("label", "库存预警");
        goods.add(g1);

        result.put("goods", goods);
        result.put("order", order);

        return result;
    }

    /**
     * 获取统计3 - 返回 labels + values 格式
     * 前端期望：{code: 200, data: {labels: [...], values: [...]}}
     */
    @GetMapping("/statistics3")
    public Map<String, Object> getStatistics3(@RequestParam(required = false) String type) {
        // 将前端的 type 参数转换为后端期望的格式
        String queryType = "";
        switch (type) {
            case "month":
                queryType = "近一个月";
                break;
            case "week":
                queryType = "近1周";
                break;
            case "hour":
                queryType = "近24小时";
                break;
            default:
                queryType = "近1周";
        }

        List<Statistics3> statsList = statisticsService.getStatistics3(queryType);

        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);

        // 前端期望的格式：{x: [...], y: [...]}
        List<String> x = new ArrayList<>();
        List<BigDecimal> y = new ArrayList<>();

        if (statsList != null && !statsList.isEmpty()) {
            for (Statistics3 stat : statsList) {
                x.add(stat.getDimension());
                y.add(stat.getValue());
            }
        }

        result.put("x", x);
        result.put("y", y);
        return result;
    }

}
