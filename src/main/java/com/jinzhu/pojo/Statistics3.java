package com.jinzhu.pojo;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
@TableName("statistics3")
public class Statistics3 {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String type; // 统计类型
    private String dimension; // 维度值
    private BigDecimal value; // 统计值
    private BigDecimal proportion; // 占比
    @TableField(fill = FieldFill.INSERT)
    private Date createTime; // 创建时间
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime; // 更新时间
}