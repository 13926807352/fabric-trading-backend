package com.jinzhu.pojo;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
@TableName("agent")
public class Agent {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId; // 关联用户ID
    private Integer agentLevel; // 代理等级
    private BigDecimal totalCommission; // 累计佣金
    private BigDecimal unsettledCommission; // 未结算佣金
    private BigDecimal settledCommission; // 已结算佣金
    private Integer status; // 状态(1:正常 0:禁用)
    @TableField(fill = FieldFill.INSERT)
    private Date createTime; // 创建时间
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime; // 更新时间
}