package com.jinzhu.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("goods_skus")
public class GoodsSkus {
    @TableId(type = IdType.AUTO)
    private Long id; // SKU ID
    private Long goodsId; // 商品ID
    private String skuCode; // SKU编码
    private BigDecimal price; // SKU售价
    private Integer stock; // SKU库存
    private String specValueIds; // 规格值ID集合
    private LocalDateTime createTime; // 创建时间
}