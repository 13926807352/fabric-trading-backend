package com.jinzhu.dto;

import lombok.Data;
import java.math.BigDecimal;

/**
 * 订单退款请求DTO
 */
@Data
public class RefundOrderDTO {
    /**
     * 退款金额
     */
    private BigDecimal refundAmount;

    /**
     * 退款原因
     */
    private String refundReason;

    /**
     * 退款备注
     */
    private String refundRemark;
}