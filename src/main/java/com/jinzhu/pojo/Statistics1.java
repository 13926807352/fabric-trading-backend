package com.jinzhu.pojo;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
@TableName("statistics1")
public class Statistics1 {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Integer totalGoods;
    private Integer totalOrder;
    private Integer totalUser;
    private BigDecimal totalSales;
    private Integer todayOrder;
    private Integer todayUser;
    private Integer todayGoods;
    private BigDecimal todaySales;
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;
}

