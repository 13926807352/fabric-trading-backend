package com.jinzhu.pojo;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
@TableName("agent_statistics")
public class AgentStatistics {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long agentId; // 代理商ID
    private String month; // 统计月份
    private Integer totalOrder; // 累计订单数
    private BigDecimal totalCommission; // 累计佣金
    private Integer newUser; // 新增下级用户数
    @TableField(fill = FieldFill.INSERT)
    private Date createTime; // 创建时间
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime; // 更新时间
}