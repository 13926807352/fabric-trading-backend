package com.jinzhu.pojo;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@TableName("goods")
public class Goods {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String name;

    @TableField(exist = false)
    private String title;

    private Long categoryId;

    private BigDecimal price;

    @TableField(exist = false)
    private BigDecimal minPrice;

    private BigDecimal originalPrice;

    @TableField(exist = false)
    private BigDecimal minOprice;

    private Integer stock;

    private Integer sales;

    @TableField(exist = false)
    private Integer actualSales;

    private Integer status;

    private String description;

    @TableField(exist = false)
    private String desc;

    private String coverImg;

    @TableField(exist = false)
    private String cover;

    private String unit;

    private Integer minStock;

    private Integer stockDisplay;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableLogic
    private Integer deleted;

    @TableField(exist = false)
    private List<GoodsSkusCard> goodsSkusCard;

    @TableField(exist = false)
    private List<GoodsSkus> goodsSkus;

    @TableField(exist = false)
    private Integer skuType;

    @TableField(exist = false)
    private Object skuValue;
}
