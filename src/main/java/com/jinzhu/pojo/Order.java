package com.jinzhu.pojo;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Data
@TableName("tb_order")
public class Order {
    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("order_no")
    private String orderNo;

    @TableField("user_id")
    private Long userId;

    @TableField("total_amount")
    private BigDecimal totalAmount;

    @TableField("pay_status")
    private Integer payStatus;

    @TableField("ship_status")
    private Integer shipStatus;

    @TableField("refund_status")
    private Integer refundStatus;

    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;

    @TableLogic
    private Integer isDeleted;

    // 前端兼容字段
    @TableField(exist = false)
    private String no;

    @TableField(exist = false)
    private BigDecimal total_price;

    @TableField(exist = false)
    private String payment_method;

    @TableField(exist = false)
    private String ship_status_str;

    @TableField(exist = false)
    private Object ship_data;

    // ... existing code ...
    @TableField(exist = false)
    private List<com.jinzhu.pojo.OrderItem> order_items;

    @TableField(exist = false)
    private Map<String, Object> user;

    @TableField(exist = false)
    private Map<String, Object> extra;

    @TableField(exist = false)
    private Map<String, Object> address;
}

