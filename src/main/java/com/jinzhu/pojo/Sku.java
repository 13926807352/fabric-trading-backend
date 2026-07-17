package com.jinzhu.pojo;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
@TableName("skus")
public class Sku {
    /**
     * 规格ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 关联商品ID
     */
    @TableField("goods_id")
    private Long goodsId;

    /**
     * 规格名称
     */
    @TableField("sku_name")
    private String skuName;

    /**
     * 规格价格
     */
    @TableField("sku_price")
    private BigDecimal skuPrice;

    /**
     * 库存数量
     */
    @TableField("stock")
    private Integer stock;

    /**
     * 状态：1-启用，0-禁用
     */
    @TableField("status")
    private Integer status;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 更新时间
     */
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;

    // 适配前端传参/返回的name字段
    public void setName(String name) {
        this.skuName = name;
    }

    public String getName() {
        return this.skuName;
    }
}