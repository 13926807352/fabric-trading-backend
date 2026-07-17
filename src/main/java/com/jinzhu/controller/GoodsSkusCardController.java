package com.jinzhu.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.jinzhu.pojo.Goods;
import com.jinzhu.pojo.GoodsSkusCard;
import com.jinzhu.pojo.GoodsSkusCardValue;
import com.jinzhu.service.GoodsService;
import com.jinzhu.service.GoodsSkusCardService;
import com.jinzhu.service.GoodsSkusCardValueService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class GoodsSkusCardController {

    private static final Logger log = LoggerFactory.getLogger(GoodsSkusCardController.class);

    @Autowired
    private GoodsSkusCardService goodsSkusCardService;

    @Autowired
    private GoodsSkusCardValueService goodsSkusCardValueService;

    @Autowired
    private GoodsService goodsService;

    /**
     * 创建规格卡
     * 前端路径: POST /api/admin/goods_skus_card
     */
    @PostMapping("/goods_skus_card")
    public Map<String, Object> createGoodsSkusCard(@RequestBody Map<String, Object> params) {
        Map<String, Object> result = new HashMap<>();
        try {
            GoodsSkusCard card = new GoodsSkusCard();

            // 字段映射：前端 goods_id -> 后端 goodsId
            if (params.get("goods_id") != null) {
                card.setGoodsId(Long.valueOf(params.get("goods_id").toString()));
            }
            if (params.get("name") != null) {
                card.setName(params.get("name").toString());
            }
            // 字段映射：前端 order -> 后端 sort
            if (params.get("order") != null) {
                card.setSort(Integer.valueOf(params.get("order").toString()));
            }

            boolean success = goodsSkusCardService.save(card);

            // 创建规格卡时，标记商品为多规格
            if (success && card.getGoodsId() != null) {
                Goods goods = goodsService.getById(card.getGoodsId());
                if (goods != null) {
                    goods.setSkuType(1);
                    goodsService.updateById(goods);
                }
            }

            result.put("code", 200);
            result.put("message", "创建成功");
            result.put("data", card);
            result.put("id", card.getId());
            result.put("success", success);
            return result;
        } catch (Exception e) {
            log.error("创建规格卡失败", e);
            result.put("code", 500);
            result.put("message", "创建失败：" + e.getMessage());
            result.put("success", false);
            return result;
        }
    }

    /**
     * 修改规格卡
     * 前端路径: POST /api/admin/goods_skus_card/{id}
     */
    @PostMapping("/goods_skus_card/{id}")
    public Map<String, Object> updateGoodsSkusCard(@PathVariable Long id, @RequestBody Map<String, Object> params) {
        Map<String, Object> result = new HashMap<>();
        try {
            GoodsSkusCard card = new GoodsSkusCard();
            card.setId(id);

            // 字段映射
            if (params.get("goods_id") != null) {
                card.setGoodsId(Long.valueOf(params.get("goods_id").toString()));
            }
            if (params.get("name") != null) {
                card.setName(params.get("name").toString());
            }
            if (params.get("order") != null) {
                card.setSort(Integer.valueOf(params.get("order").toString()));
            }

            boolean success = goodsSkusCardService.updateById(card);

            result.put("code", 200);
            result.put("message", "修改成功");
            result.put("data", card);
            result.put("success", success);
            return result;
        } catch (Exception e) {
            log.error("修改规格卡失败，ID: {}", id, e);
            result.put("code", 500);
            result.put("message", "修改失败：" + e.getMessage());
            result.put("success", false);
            return result;
        }
    }

    /**
     * 删除规格卡
     * 前端路径: POST /api/admin/goods_skus_card/{id}/delete
     */
    @PostMapping("/goods_skus_card/{id}/delete")
    public Map<String, Object> deleteGoodsSkusCard(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            // 获取规格卡关联的商品ID
            GoodsSkusCard card = goodsSkusCardService.getById(id);
            boolean success = goodsSkusCardService.removeById(id);

            // 如果删除后该商品无规格卡，标记为单规格
            if (success && card != null && card.getGoodsId() != null) {
                LambdaQueryWrapper<GoodsSkusCard> wrapper = new LambdaQueryWrapper<>();
                wrapper.eq(GoodsSkusCard::getGoodsId, card.getGoodsId());
                long count = goodsSkusCardService.count(wrapper);
                if (count == 0) {
                    Goods goods = goodsService.getById(card.getGoodsId());
                    if (goods != null) {
                        goods.setSkuType(0);
                        goodsService.updateById(goods);
                    }
                }
            }

            result.put("code", 200);
            result.put("message", "删除成功");
            result.put("success", success);
            return result;
        } catch (Exception e) {
            log.error("删除规格卡失败，ID: {}", id, e);
            result.put("code", 500);
            result.put("message", "删除失败：" + e.getMessage());
            result.put("success", false);
            return result;
        }
    }

    /**
     * 规格卡排序
     * 前端路径: POST /api/admin/goods_skus_card/sort
     */
    @PostMapping("/goods_skus_card/sort")
    public Map<String, Object> sortGoodsSkusCard(@RequestBody Map<String, Object> params) {
        Map<String, Object> result = new HashMap<>();
        try {
            @SuppressWarnings("unchecked")
            List<Map<String, Object>> sortdata = (List<Map<String, Object>>) params.get("sortdata");

            if (sortdata != null && !sortdata.isEmpty()) {
                List<GoodsSkusCard> cards = new ArrayList<>();
                for (Map<String, Object> item : sortdata) {
                    GoodsSkusCard card = new GoodsSkusCard();
                    card.setId(Long.valueOf(item.get("id").toString()));
                    // 字段映射：前端 order -> 后端 sort
                    card.setSort(Integer.valueOf(item.get("order").toString()));
                    cards.add(card);
                }
                goodsSkusCardService.updateBatchById(cards);
            }

            result.put("code", 200);
            result.put("message", "排序成功");
            result.put("success", true);
            return result;
        } catch (Exception e) {
            log.error("规格卡排序失败", e);
            result.put("code", 500);
            result.put("message", "排序失败：" + e.getMessage());
            result.put("success", false);
            return result;
        }
    }

    /**
     * 创建规格值
     * 前端路径: POST /api/admin/goods_skus_card_value
     */
    @PostMapping("/goods_skus_card_value")
    public Map<String, Object> createGoodsSkusCardValue(@RequestBody Map<String, Object> params) {
        Map<String, Object> result = new HashMap<>();
        try {
            GoodsSkusCardValue value = new GoodsSkusCardValue();

            // 字段映射：前端 goods_skus_card_id -> 后端 cardId
            if (params.get("goods_skus_card_id") != null) {
                value.setCardId(Long.valueOf(params.get("goods_skus_card_id").toString()));
            }
            if (params.get("value") != null) {
                value.setValue(params.get("value").toString());
            }
            if (params.get("order") != null) {
                value.setSort(Integer.valueOf(params.get("order").toString()));
            }

            boolean success = goodsSkusCardValueService.save(value);

            result.put("code", 200);
            result.put("message", "创建成功");
            result.put("data", value);
            result.put("id", value.getId());
            result.put("success", success);
            return result;
        } catch (Exception e) {
            log.error("创建规格值失败", e);
            result.put("code", 500);
            result.put("message", "创建失败：" + e.getMessage());
            result.put("success", false);
            return result;
        }
    }

    /**
     * 修改规格值
     * 前端路径: POST /api/admin/goods_skus_card_value/{id}
     */
    @PostMapping("/goods_skus_card_value/{id}")
    public Map<String, Object> updateGoodsSkusCardValue(@PathVariable Long id, @RequestBody Map<String, Object> params) {
        Map<String, Object> result = new HashMap<>();
        try {
            GoodsSkusCardValue value = new GoodsSkusCardValue();
            value.setId(id);

            // 字段映射
            if (params.get("goods_skus_card_id") != null) {
                value.setCardId(Long.valueOf(params.get("goods_skus_card_id").toString()));
            }
            if (params.get("value") != null) {
                value.setValue(params.get("value").toString());
            }
            if (params.get("order") != null) {
                value.setSort(Integer.valueOf(params.get("order").toString()));
            }

            boolean success = goodsSkusCardValueService.updateById(value);

            result.put("code", 200);
            result.put("message", "修改成功");
            result.put("data", value);
            result.put("success", success);
            return result;
        } catch (Exception e) {
            log.error("修改规格值失败，ID: {}", id, e);
            result.put("code", 500);
            result.put("message", "修改失败：" + e.getMessage());
            result.put("success", false);
            return result;
        }
    }

    /**
     * 删除规格值
     * 前端路径: POST /api/admin/goods_skus_card_value/{id}/delete
     */
    @PostMapping("/goods_skus_card_value/{id}/delete")
    public Map<String, Object> deleteGoodsSkusCardValue(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            boolean success = goodsSkusCardValueService.removeById(id);

            result.put("code", 200);
            result.put("message", "删除成功");
            result.put("success", success);
            return result;
        } catch (Exception e) {
            log.error("删除规格值失败，ID: {}", id, e);
            result.put("code", 500);
            result.put("message", "删除失败：" + e.getMessage());
            result.put("success", false);
            return result;
        }
    }

    /**
     * 选择并设置商品规格卡
     * 前端路径: POST /api/admin/goods_skus_card/{id}/set
     */
    @PostMapping("/goods_skus_card/{id}/set")
    public Map<String, Object> chooseAndSetGoodsSkusCard(@PathVariable Long id, @RequestBody Map<String, Object> params) {
        Map<String, Object> result = new HashMap<>();
        try {
            // 这里实现具体的业务逻辑
            result.put("code", 200);
            result.put("message", "设置成功");
            result.put("success", true);
            return result;
        } catch (Exception e) {
            log.error("设置规格卡失败，ID: {}", id, e);
            result.put("code", 500);
            result.put("message", "设置失败：" + e.getMessage());
            result.put("success", false);
            return result;
        }
    }

    /**
     * 新增：设置商品为单规格，删除所有规格卡片
     * 前端路径: POST /api/admin/goods_skus_card/set_single/{goodsId}
     */
    @PostMapping("/goods_skus_card/set_single/{goodsId}")
    public Map<String, Object> setSingleSpec(@PathVariable Long goodsId) {
        Map<String, Object> result = new HashMap<>();
        try {
            // 1. 删除该商品所有规格卡片
            LambdaQueryWrapper<GoodsSkusCard> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(GoodsSkusCard::getGoodsId, goodsId);
            goodsSkusCardService.remove(wrapper);

            // 2. 删除该商品所有规格值
            LambdaQueryWrapper<GoodsSkusCardValue> valueWrapper = new LambdaQueryWrapper<>();
            valueWrapper.eq(GoodsSkusCardValue::getCardId, goodsId);
            goodsSkusCardValueService.remove(valueWrapper);

            // 3. 更新商品为单规格
            Goods goods = goodsService.getById(goodsId);
            if (goods != null) {
                goods.setSkuType(0);
                goodsService.updateById(goods);
            }

            result.put("code", 200);
            result.put("message", "已设为单规格");
            result.put("success", true);
        } catch (Exception e) {
            log.error("设置单规格失败，商品ID: {}", goodsId, e);
            result.put("code", 500);
            result.put("message", "失败：" + e.getMessage());
            result.put("success", false);
        }
        return result;
    }
}