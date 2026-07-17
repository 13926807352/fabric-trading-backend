package com.jinzhu.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.pojo.Agent;
import com.jinzhu.pojo.DistributionSetting;
import com.jinzhu.pojo.UserBill;
import com.jinzhu.service.AgentService;
import com.jinzhu.service.DistributionSettingService;
import com.jinzhu.service.UserBillService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class DistributionController {

    @Resource
    private AgentService agentService;
    @Resource
    private UserBillService userBillService;
    @Resource
    private DistributionSettingService distributionSettingService;

    /**
     * 分页查询代理商列表
     * 前端接口：/admin/agent/{page}
     */
    @GetMapping("/agent/{page}")
    public Map<String, Object> getAgentList(@PathVariable Integer page,
                                            @RequestParam(required = false) String query) {
        Page<Agent> pageParam = new Page<>(page, 10);
        IPage<Agent> resultPage = agentService.getAgentList(pageParam, query);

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
     * 分页查询分销订单账单
     * 前端接口：/admin/user_bill/{page}
     */
    @GetMapping("/user_bill/{page}")
    public Map<String, Object> getAgentOrderList(@PathVariable Integer page,
                                                 @RequestParam(required = false) String query) {
        Page<UserBill> pageParam = new Page<>(page, 10);
        IPage<UserBill> resultPage = userBillService.getAgentOrderList(pageParam, query);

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
     * 获取分销统计数据
     * 前端接口：/admin/agent/statistics
     */
    @GetMapping("/agent/statistics")
    public Map<String, Object> getAgentStatistics() {
        return agentService.getAgentStatistics();
    }

    /**
     * 获取分销配置
     * 前端接口：/admin/distribution_setting/get
     */
    @GetMapping("/distribution_setting/get")
    public DistributionSetting getConfig() {
        return distributionSettingService.getConfig();
    }

    /**
     * 修改分销配置
     * 前端接口：/admin/distribution_setting/set
     */
    @PostMapping("/distribution_setting/set")
    public boolean setConfig(@RequestBody DistributionSetting setting) {
        return distributionSettingService.setConfig(setting);
    }
}