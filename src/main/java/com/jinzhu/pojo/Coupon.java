package com.jinzhu.pojo;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 优惠券实体类
 */
@Data
public class Coupon {
    /** 优惠券ID */
    private Long id;
    /** 优惠券名称 */
    private String name;
    /** 优惠券类型 */
    private Integer type;

    /**
     * 优惠券金额/折扣率
     * 使用 JsonProperty 和 JsonAlias 确保兼容前端 value 字段
     */
    @JsonProperty("value")
    @JsonAlias({"value", "amount"})
    private BigDecimal amount;

    /**
     * 最低使用订单金额
     * 映射前端 min_price 字段
     */
    @JsonProperty("min_price")
    @JsonAlias({"min_price", "minOrderAmount"})
    private BigDecimal minOrderAmount;

    /** 生效时间 */
    @JsonProperty("start_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date startTime;

    /** 失效时间 */
    @JsonProperty("end_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date endTime;

    /** 状态 */
    private Integer status;
    /** 创建时间 */
    private Date createTime;
    /** 更新时间 */
    private Date updateTime;
}
