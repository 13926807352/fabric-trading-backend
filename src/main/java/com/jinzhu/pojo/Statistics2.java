package com.jinzhu.pojo;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
@TableName("statistics2")
public class Statistics2 {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String date; // 统计日期
    private Integer orderCount; // 订单数
    private BigDecimal salesAmount; // 销售额
    private Integer userAdd; // 新增用户数
    @TableField(fill = FieldFill.INSERT)
    private Date createTime; // 创建时间
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime; // 更新时间
}