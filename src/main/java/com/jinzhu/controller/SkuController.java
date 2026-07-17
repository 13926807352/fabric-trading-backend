package com.jinzhu.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.pojo.Sku;
import com.jinzhu.service.SkuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/skus")
public class SkuController {

    @Autowired
    private SkuService skuService;

    // 【关键】前端默认走这个 GET /api/admin/skus
    @GetMapping
    public Map<String, Object> listAll() {
        Map<String, Object> result = new HashMap<>();
        List<Sku> list = skuService.list(); // 查全表，最简单、最稳
        result.put("code", 200);
        result.put("message", "success");
        result.put("data", list); // 前端要的就是 data: [...]
        return result;
    }

    // 分页兼容（前端可能调用 /api/admin/skus/1）
    @GetMapping("/{page}")
    public Map<String, Object> getSkusList(
            @PathVariable Integer page,
            @RequestParam(defaultValue = "10") Integer size) {

        Map<String, Object> result = new HashMap<>();
        Page<Sku> pageObj = new Page<>(page, size);
        IPage<Sku> pageData = skuService.getSkuList(pageObj);

        Map<String, Object> data = new HashMap<>();
        data.put("list", pageData.getRecords() == null ? Collections.emptyList() : pageData.getRecords());
        data.put("count", pageData.getTotal());
        data.put("page", pageData.getCurrent());
        data.put("size", pageData.getSize());

        result.put("code", 200);
        result.put("message", "success");
        result.put("data", data);
        return result;
    }

    // 新增：兜底所有字段，保证数据库不报错、一定入库
    @PostMapping
    public Map<String, Object> createSkus(@RequestBody Sku sku) {
        Map<String, Object> result = new HashMap<>();
        try {
            // 全部兜底，数据库不会报错
            if (sku.getGoodsId() == null) sku.setGoodsId(0L);
            if (sku.getSkuName() == null || sku.getSkuName().isEmpty()) sku.setSkuName("默认规格");
            if (sku.getSkuPrice() == null) sku.setSkuPrice(java.math.BigDecimal.ZERO);
            if (sku.getStock() == null) sku.setStock(0);
            if (sku.getStatus() == null) sku.setStatus(1);

            boolean ok = skuService.save(sku);
            System.out.println("保存结果：" + ok + "，ID：" + sku.getId());

            result.put("code", 200);
            result.put("message", "创建成功");
            result.put("data", sku);
        } catch (Exception e) {
            e.printStackTrace();
            result.put("code", 500);
            result.put("message", "创建失败：" + e.getMessage());
        }
        return result;
    }

    @PostMapping("/{id}")
    public Map<String, Object> updateSkus(@PathVariable Long id, @RequestBody Sku sku) {
        sku.setId(id);
        boolean ok = skuService.updateById(sku);
        Map<String, Object> res = new HashMap<>();
        res.put("code", ok ? 200 : 500);
        res.put("message", ok ? "修改成功" : "修改失败");
        return res;
    }

    @PostMapping("/delete_all")
    public Map<String, Object> deleteSkus(@RequestBody Map<String, Long[]> params) {
        Long[] ids = params.get("ids");
        boolean ok = skuService.deleteBatch(ids);
        Map<String, Object> res = new HashMap<>();
        res.put("code", ok ? 200 : 500);
        res.put("message", ok ? "删除成功" : "删除失败");
        return res;
    }

    @PostMapping("/{id}/update_status")
    public Map<String, Object> updateStatus(@PathVariable Long id, @RequestBody Map<String, Integer> params) {
        Integer status = params.get("status");
        boolean ok = skuService.updateSkuStatus(id, status);
        Map<String, Object> res = new HashMap<>();
        res.put("code", ok ? 200 : 500);
        res.put("message", ok ? "状态成功" : "状态失败");
        return res;
    }
}