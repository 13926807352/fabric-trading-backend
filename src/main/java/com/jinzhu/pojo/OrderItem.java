package com.jinzhu.pojo;

import com.baomidou.mybatisplus.annotation.*;
import com.jinzhu.pojo.Goods;
import com.jinzhu.pojo.GoodsSkus;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Map;

@Data
@TableName("tb_order_item")
public class OrderItem {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long orderId;
    private Long goodsId;
    private Long skusId;
    private Integer quantity;
    private BigDecimal price;
    private BigDecimal totalPrice;

    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;

    @TableLogic
    private Integer isDeleted;

    @TableField(exist = false)
    private Goods goodsItem;

    @TableField(exist = false)
    private GoodsSkus goodsSkus;

    @TableField(exist = false)
    private String sku;

    @TableField(exist = false)
    private Integer num;
}

