package com.jinzhu.pojo;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
@TableName("user_bill")
public class UserBill {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId; // 用户ID
    private Long agentId; // 代理商ID
    private Long orderId; // 关联订单ID
    private BigDecimal commission; // 分销佣金金额
    private Integer billType; // 账单类型
    private Integer level; // 分销等级
    private Integer status; // 状态
    @TableField(fill = FieldFill.INSERT)
    private Date createTime; // 创建时间
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime; // 更新时间
}