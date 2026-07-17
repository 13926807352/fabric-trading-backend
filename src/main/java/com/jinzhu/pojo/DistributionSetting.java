package com.jinzhu.pojo;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
@TableName("distribution_setting")
public class DistributionSetting {
    @TableId(type = IdType.AUTO)
    private Long id;
    private BigDecimal commissionRatio; // 分销佣金比例
    private BigDecimal level1Ratio; // 一级分销比例
    private BigDecimal level2Ratio; // 二级分销比例
    private BigDecimal minWithdraw; // 最低提现金额
    private Integer status; // 状态(1:启用 0:禁用)
    @TableField(fill = FieldFill.INSERT)
    private Date createTime; // 创建时间
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime; // 更新时间
}