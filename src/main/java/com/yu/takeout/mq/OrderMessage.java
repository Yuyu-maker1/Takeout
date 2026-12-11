package com.yu.takeout.mq;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 订单事件消息体
 */
@Data
@NoArgsConstructor
public class OrderMessage implements Serializable {

    private Long orderId;
    private String orderNumber;
    private BigDecimal amount;
    private LocalDateTime createdAt;
    private String event;

    /** 失败重试次数，超过 3 次后进入死信队列 */
    private Integer retryCount;

    public OrderMessage(Long orderId, String orderNumber, BigDecimal amount,
                        LocalDateTime createdAt, String event) {
        this.orderId = orderId;
        this.orderNumber = orderNumber;
        this.amount = amount;
        this.createdAt = createdAt;
        this.event = event;
        this.retryCount = 0;
    }
}
