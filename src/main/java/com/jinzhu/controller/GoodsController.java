package com.jinzhu.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinzhu.pojo.*;
import com.jinzhu.service.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 商品控制器（对接前端goods.js接口）
 */
@RestController
@RequestMapping("/api/admin/goods")
public class GoodsController {

    private static final Logger log = LoggerFactory.getLogger(GoodsController.class);

    @Autowired
    private GoodsService goodsService;

    @Autowired
    private GoodsBannerService goodsBannerService;

    @Autowired
    private GoodsSkusService goodsSkusService;

    @Autowired
    private GoodsSkusCardService goodsSkusCardService;

    @Autowired
    private GoodsSkusCardValueService goodsSkusCardValueService;

    @Autowired
    private CategoryService categoryService;

    /**
     * 前端字段映射到后端实体
     * 支持字段：title->name, cover->coverImg, desc->description,
     *          minPrice->price, minOprice->originalPrice
     */
    private void mapFrontendFieldsToBackend(Goods goods) {
        if (goods == null) return;

        if ((goods.getName() == null || goods.getName().trim().isEmpty())
                && goods.getTitle() != null && !goods.getTitle().trim().isEmpty()) {
            goods.setName(goods.getTitle());
        }

        if (goods.getCoverImg() == null && goods.getCover() != null) {
            goods.setCoverImg(goods.getCover());
        }

        if (goods.getDescription() == null && goods.getDesc() != null) {
            goods.setDescription(goods.getDesc());
        }

        if (goods.getPrice() == null && goods.getMinPrice() != null) {
            goods.setPrice(goods.getMinPrice());
        }

        if (goods.getOriginalPrice() == null && goods.getMinOprice() != null) {
            goods.setOriginalPrice(goods.getMinOprice());
        }
    }

    /**
     * 设置商品默认值
     */
    private void setGoodsDefaults(Goods goods) {
        if (goods == null) return;

        if (goods.getSales() == null) goods.setSales(0);
        if (goods.getDeleted() == null) goods.setDeleted(0);
        if (goods.getStatus() == null) goods.setStatus(1);
        if (goods.getStock() == null) goods.setStock(0);
    }

    /**
     * 分页查询商品列表
     */
    @GetMapping("/{page}")
    public Map<String, Object> getGoodsList(
            @PathVariable Integer page,
            @RequestParam(required = false) String tab,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) Long category_id) {

        Map<String, Object> result = new HashMap<>();

        try {
            if (page == null || page < 1) {
                page = 1;
            }

            Map<String, Object> params = new HashMap<>();
            if (tab != null && !tab.isEmpty()) {
                params.put("tab", tab);
            }
            if (title != null && !title.isEmpty()) {
                params.put("title", title);
            }
            if (category_id != null) {
                params.put("category_id", category_id);
            }

            Page<Goods> pageParam = new Page<>(page, 10);
            IPage<Goods> goodsPage = goodsService.getGoodsList(pageParam, params);

            List<Goods> records = goodsPage.getRecords() != null ? goodsPage.getRecords() : new ArrayList<>();
            List<Map<String, Object>> frontendData = new ArrayList<>();

            List<Category> allCategories = categoryService.list();
            Map<Long, String> categoryMap = new HashMap<>();
            for (Category cat : allCategories) {
                categoryMap.put(cat.getId(), cat.getName());
            }

            for (Goods goods : records) {
                Map<String, Object> item = new HashMap<>();
                item.put("id", goods.getId());
                item.put("title", goods.getName() != null ? goods.getName() : "");

                String coverImg = goods.getCoverImg();
                if (coverImg == null || coverImg.trim().isEmpty()) {
                    coverImg = "/images/default-goods.png";
                } else {
                    if (!coverImg.startsWith("http")) {
                        if (!coverImg.startsWith("/")) {
                            coverImg = "/" + coverImg;
                        }
                    }
                }
                item.put("cover", coverImg);

                item.put("min_price", goods.getPrice() != null ? goods.getPrice() : BigDecimal.ZERO);
                item.put("min_oprice", goods.getOriginalPrice() != null ? goods.getOriginalPrice() : BigDecimal.ZERO);
                item.put("stock", goods.getStock() != null ? goods.getStock() : 0);
                item.put("status", goods.getStatus() != null ? goods.getStatus() : 0);
                item.put("sale_count", goods.getSales() != null ? goods.getSales() : 0);
                item.put("create_time", goods.getCreateTime() != null ? goods.getCreateTime().toString() : "");
                item.put("category_id", goods.getCategoryId());

                Map<String, Object> categoryInfo = new HashMap<>();
                Long categoryId = goods.getCategoryId();
                if (categoryId != null && categoryId > 0) {
                    categoryInfo.put("id", categoryId);
                    categoryInfo.put("name", categoryMap.getOrDefault(categoryId, "未分类"));
                } else {
                    categoryInfo.put("id", 0);
                    categoryInfo.put("name", "未分类");
                }
                item.put("category", categoryInfo);

                item.put("sku_type", 0);
                item.put("sku_value", null);
                item.put("goods_skus", new ArrayList<>());
                item.put("goods_banner", new ArrayList<>());
                item.put("content", null);
                item.put("ischeck", 1);
                item.put("name", goods.getName());
                item.put("coverImg", coverImg);
                item.put("price", goods.getPrice());
                item.put("originalPrice", goods.getOriginalPrice());
                item.put("sales", goods.getSales());
                item.put("description", goods.getDescription());

                frontendData.add(item);
            }

            result.put("code", 200);
            result.put("message", "success");

            Map<String, Object> data = new HashMap<>();
            data.put("list", frontendData);
            data.put("totalCount", goodsPage.getTotal());
            data.put("page", goodsPage.getCurrent());
            data.put("size", goodsPage.getSize());
            data.put("totalPages", goodsPage.getPages());

            result.put("data", data);

            result.put("list", frontendData);
            result.put("count", goodsPage.getTotal());
            result.put("totalCount", goodsPage.getTotal());
            result.put("page", goodsPage.getCurrent());
            result.put("size", goodsPage.getSize());
            result.put("totalPages", goodsPage.getPages());

        } catch (Exception e) {
            e.printStackTrace();
            result.put("code", 500);
            result.put("message", "查询失败：" + e.getMessage());

            Map<String, Object> data = new HashMap<>();
            data.put("list", new ArrayList<>());
            data.put("count", 0);
            data.put("totalCount", 0);
            data.put("page", page != null && page > 0 ? page : 1);
            data.put("size", 10);
            data.put("totalPages", 0);
            result.put("data", data);

            result.put("list", new ArrayList<>());
            result.put("count", 0);
            result.put("totalCount", 0);
            result.put("page", page != null && page > 0 ? page : 1);
            result.put("size", 10);
            result.put("totalPages", 0);
        }

        return result;
    }

    // 批量修改商品状态
    @PostMapping("/changestatus")
    public boolean updateGoodsStatus(@RequestBody Map<String, Object> params) {
        List<Long> ids = (List<Long>) params.get("ids");
        Integer status = (Integer) params.get("status");
        return goodsService.updateGoodsStatus(ids, status);
    }

    // 创建商品
    @PostMapping
    public Map<String, Object> createGoods(@RequestBody Goods goods) {
        Map<String, Object> result = new HashMap<>();
        try {
            if (goods == null) {
                result.put("code", 400);
                result.put("message", "商品数据不能为空");
                result.put("success", false);
                return result;
            }

            // 自动转换前端字段
            mapFrontendFieldsToBackend(goods);
            setGoodsDefaults(goods);

            // 为必填字段设置默认值（如果前端没有传递）
            if (goods.getCategoryId() == null) {
                goods.setCategoryId(0L);
            }
            if (goods.getPrice() == null) {
                goods.setPrice(BigDecimal.ZERO);
            }
            if (goods.getOriginalPrice() == null) {
                goods.setOriginalPrice(BigDecimal.ZERO);
            }
            if (goods.getStock() == null) {
                goods.setStock(0);
            }
            if (goods.getStatus() == null) {
                goods.setStatus(1);
            }

            // 校验必填字段
            if (goods.getName() == null || goods.getName().trim().isEmpty()) {
                result.put("code", 400);
                result.put("message", "商品名称不能为空");
                result.put("success", false);
                return result;
            }

            boolean success = goodsService.save(goods);
            result.put("code", 200);
            result.put("message", "创建成功");
            result.put("success", success);
            return result;
        } catch (Exception e) {
            log.error("创建商品失败，参数: {}", goods, e);
            result.put("code", 500);
            result.put("message", "创建失败：" + e.getMessage());
            result.put("success", false);
            return result;
        }
    }

    // 修改商品
    @PostMapping("/{id}")
    public Map<String, Object> updateGoods(@PathVariable Long id, @RequestBody Goods goods) {
        Map<String, Object> result = new HashMap<>();
        try {
            goods.setId(id);

            // 自动转换前端字段
            mapFrontendFieldsToBackend(goods);

            boolean success = goodsService.updateById(goods);
            result.put("code", 200);
            result.put("message", "修改成功");
            result.put("success", success);
            return result;
        } catch (Exception e) {
            log.error("修改商品失败，ID: {}, 参数: {}", id, goods, e);
            result.put("code", 500);
            result.put("message", "修改失败：" + e.getMessage());
            result.put("success", false);
            return result;
        }
    }

    // 批量软删除商品
    @PostMapping("/delete_all")
    public boolean deleteGoods(@RequestBody Map<String, List<Long>> params) {
        List<Long> ids = params.get("ids");
        return goodsService.removeByIds(ids);
    }

    // 恢复商品
    @PostMapping("/restore")
    public boolean restoreGoods(@RequestBody Map<String, List<Long>> params) {
        List<Long> ids = params.get("ids");
        return goodsService.restoreGoods(ids);
    }

    // 物理删除商品
    @PostMapping("/destroy")
    public boolean destroyGoods(@RequestBody Map<String, List<Long>> params) {
        List<Long> ids = params.get("ids");
        return goodsService.destroyGoods(ids);
    }

    // 查询商品详情
    @GetMapping("/read/{id}")
    public Map<String, Object> readGoods(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            Goods goods = goodsService.getById(id);
            if (goods == null) {
                result.put("code", 404);
                result.put("message", "商品不存在");
                result.put("data", null);
                return result;
            }

            Map<String, Object> data = new HashMap<>();
            data.put("id", goods.getId());
            data.put("name", goods.getName());
            data.put("title", goods.getName());
            data.put("cover", goods.getCoverImg());
            data.put("coverImg", goods.getCoverImg());
            data.put("price", goods.getPrice());
            data.put("minPrice", goods.getPrice());
            data.put("originalPrice", goods.getOriginalPrice());
            data.put("minOprice", goods.getOriginalPrice());
            data.put("stock", goods.getStock());
            data.put("sales", goods.getSales());
            data.put("status", goods.getStatus());
            data.put("description", goods.getDescription());
            data.put("desc", goods.getDescription());
            data.put("unit", goods.getUnit());
            data.put("minStock", goods.getMinStock());
            data.put("stockDisplay", goods.getStockDisplay());
            data.put("categoryId", goods.getCategoryId());
            data.put("create_time", goods.getCreateTime());
            data.put("update_time", goods.getUpdateTime());

            // 仅添加这一行容错：防止cards为null导致后续循环NPE
            List<GoodsSkusCard> cards = goodsSkusCardService.lambdaQuery()
                    .eq(GoodsSkusCard::getGoodsId, id)
                    .orderByAsc(GoodsSkusCard::getSort)
                    .list();
            if (cards == null) cards = new ArrayList<>(); // 新增的唯一容错行

            for (GoodsSkusCard card : cards) {
                List<GoodsSkusCardValue> values = goodsSkusCardValueService.lambdaQuery()
                        .eq(GoodsSkusCardValue::getCardId, card.getId())
                        .orderByAsc(GoodsSkusCardValue::getSort)
                        .list();
                card.setGoodsSkusCardValue(values != null ? values : new ArrayList<>());
            }
            data.put("goodsSkusCard", cards);

            List<GoodsSkus> skus = goodsSkusService.lambdaQuery()
                    .eq(GoodsSkus::getGoodsId, id)
                    .list();
            data.put("goodsSkus", skus != null ? skus : new ArrayList<>());

            result.put("goodsBanner", goodsBannerService.lambdaQuery().eq(GoodsBanner::getGoodsId, id).list());
            data.put("goodsBanner", goodsBannerService.lambdaQuery().eq(GoodsBanner::getGoodsId, id).list());

            data.put("sku_type", 0);
            data.put("skuType", 0);

            Map<String, Object> skuValue = new HashMap<>();
            skuValue.put("oprice", 0);
            skuValue.put("pprice", 0);
            skuValue.put("cprice", 0);
            skuValue.put("weight", 0);
            skuValue.put("volume", 0);
            data.put("sku_value", skuValue);
            data.put("skuValue", skuValue);

            result.put("code", 200);
            result.put("message", "success");
            result.put("data", data);

            return result; // 修正原代码错误：原代码直接return data，改为return result（保证返回结构统一）
        } catch (Exception e) {
            log.error("查询商品详情失败，ID: {}", id, e);
            result.put("code", 500);
            result.put("message", "查询失败：" + e.getMessage());

            Map<String, Object> emptyData = new HashMap<>();
            emptyData.put("goodsSkusCard", new ArrayList<>());
            emptyData.put("goodsSkus", new ArrayList<>());
            emptyData.put("sku_type", 0);
            emptyData.put("sku_value", new HashMap<>());
            result.put("data", emptyData);

            return result;
        }
    }

    /**
     * 设置商品轮播图
     * @param id 商品ID
     * @param banners 轮播图列表
     * @return 统一格式的响应结果
     */
    @PostMapping("/banners/{id}")
    public Map<String, Object> setGoodsBanner(
            @PathVariable Long id,
            @RequestBody(required = false) List<GoodsBanner> banners) {

        Map<String, Object> result = new HashMap<>();
        log.info("开始处理商品轮播图更新请求，商品ID: {}, 轮播图数据: {}", id, banners);

        try {
            // 1. 基础参数校验
            if (id == null || id <= 0) {
                log.warn("商品轮播图更新失败：商品ID不合法，ID: {}", id);
                result.put("code", 400);
                result.put("message", "商品ID不能为空且必须为正整数");
                result.put("success", false);
                return result;
            }

            // 2. 校验商品是否存在
            Goods existGoods = goodsService.getById(id);
            if (existGoods == null) {
                log.warn("商品轮播图更新失败：商品不存在，ID: {}", id);
                result.put("code", 404);
                result.put("message", "商品不存在");
                result.put("success", false);
                return result;
            }

            // 3. 处理空轮播图（前端传空列表则清空轮播图）
            List<GoodsBanner> bannerList = banners != null ? banners : new ArrayList<>();

            // 4. 轮播图数据校验 & 预处理（补全商品ID、默认值）
            for (int i = 0; i < bannerList.size(); i++) {
                GoodsBanner banner = bannerList.get(i);
                if (banner == null) {
                    bannerList.remove(i);
                    i--;
                    log.warn("商品轮播图更新：过滤空的轮播图数据，商品ID: {}", id);
                    continue;
                }

                // 强制绑定商品ID（防止前端传错）
                banner.setGoodsId(id);

                // 设置默认排序值
                if (banner.getSort() == null || banner.getSort() <= 0) {
                    banner.setSort(i + 1); // 按传入顺序设置排序值
                }

                // 图片地址非空校验（单个轮播图必须有图片）
                String imgUrl = banner.getImgUrl();
                if (imgUrl == null || imgUrl.trim().isEmpty()) {
                    log.warn("商品轮播图更新失败：轮播图图片地址不能为空，商品ID: {}, 轮播图索引: {}", id, i);
                    result.put("code", 400);
                    result.put("message", "第" + (i + 1) + "张轮播图的图片地址不能为空");
                    result.put("success", false);
                    return result;
                }

                // 图片地址格式预处理（统一路径格式）
                if (!imgUrl.startsWith("http") && !imgUrl.startsWith("/")) {
                    banner.setImgUrl("/" + imgUrl);
                    log.debug("商品轮播图图片地址格式修正：{} -> {}", imgUrl, banner.getImgUrl());
                }
            }

            // 5. 调用服务层更新轮播图
            boolean operationResult = goodsBannerService.setGoodsBanner(id, bannerList);

            // 6. 响应结果处理
            if (operationResult) {
                log.info("商品轮播图更新成功，商品ID: {}, 轮播图数量: {}", id, bannerList.size());
                result.put("code", 200);
                result.put("message", "轮播图更新成功");
                result.put("success", true);
                result.put("data", bannerList.size()); // 返回更新的轮播图数量
            } else {
                log.error("商品轮播图更新失败：服务层执行返回false，商品ID: {}", id);
                result.put("code", 500);
                result.put("message", "轮播图更新失败，请重试");
                result.put("success", false);
            }

        } catch (IllegalArgumentException e) {
            // 参数异常捕获
            log.error("商品轮播图更新参数异常，商品ID: {}", id, e);
            result.put("code", 400);
            result.put("message", "参数错误：" + e.getMessage());
            result.put("success", false);
        } catch (Exception e) {
            // 通用异常捕获
            log.error("商品轮播图更新系统异常，商品ID: {}", id, e);
            result.put("code", 500);
            result.put("message", "服务器内部错误：" + e.getMessage());
            result.put("success", false);
        }

        return result;
    }

    // 修改商品SKU
    @PostMapping("/updateskus/{id}")
    public Map<String, Object> updateGoodsSkus(@PathVariable Long id, @RequestBody Map<String, Object> params) {
        Map<String, Object> result = new HashMap<>();
        try {
            Integer skuType = (Integer) params.get("sku_type");
            Object skuValue = params.get("sku_value");
            @SuppressWarnings("unchecked")
            List<Map<String, Object>> goodsSkusList = (List<Map<String, Object>>) params.get("goodsSkus");

            if (skuType != null) {
                Goods goods = new Goods();
                goods.setId(id);
                goods.setSkuType(skuType);
                goodsService.updateById(goods);
            }

            if (goodsSkusList != null && !goodsSkusList.isEmpty()) {
                List<GoodsSkus> skus = new ArrayList<>();
                for (Map<String, Object> skuMap : goodsSkusList) {
                    GoodsSkus sku = new GoodsSkus();
                    sku.setGoodsId(id);

                    if (skuMap.get("id") != null) {
                        sku.setId(Long.valueOf(skuMap.get("id").toString()));
                    }
                    if (skuMap.get("price") != null) {
                        sku.setPrice(new BigDecimal(skuMap.get("price").toString()));
                    }
                    if (skuMap.get("stock") != null) {
                        sku.setStock(Integer.valueOf(skuMap.get("stock").toString()));
                    }
                    if (skuMap.get("code") != null) {
                        sku.setSkuCode(skuMap.get("code").toString());
                    }

                    skus.add(sku);
                }

                if (!skus.isEmpty()) {
                    goodsSkusService.saveOrUpdateBatch(skus);
                }
            }

            result.put("code", 200);
            result.put("message", "更新成功");
            result.put("success", true);
        } catch (Exception e) {
            log.error("更新商品SKU失败，ID: {}", id, e);
            result.put("code", 500);
            result.put("message", "更新失败：" + e.getMessage());
            result.put("success", false);
        }
        return result;
    }
}