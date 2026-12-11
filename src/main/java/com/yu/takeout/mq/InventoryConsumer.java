package com.yu.takeout.mq;

import com.rabbitmq.client.Channel;
import com.yu.takeout.config.RabbitMqConfig;
import com.yu.takeout.entity.OrderDetail;
import com.yu.takeout.mapper.DishInventoryMapper;
import com.yu.takeout.mapper.OrderDetailMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;

/**
 * 库存服务：监听订单创建消息并异步扣减库存。
 * PPT 要点：手动 ACK；失败最多重试 3 次，超过后 NACK(requeue=false) 进入死信队列。
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class InventoryConsumer {

    private static final int MAX_RETRY = 3;

    private final OrderDetailMapper orderDetailMapper;
    private final DishInventoryMapper inventoryMapper;
    private final RabbitTemplate rabbitTemplate;

    @RabbitListener(queues = RabbitMqConfig.INVENTORY_QUEUE,
            containerFactory = "rabbitListenerContainerFactory")
    public void handle(OrderMessage message, Message amqpMessage, Channel channel) throws IOException {
        long deliveryTag = amqpMessage.getMessageProperties().getDeliveryTag();
        try {
            List<OrderDetail> details = orderDetailMapper.selectByOrderId(message.getOrderId());
            if (details == null || details.isEmpty()) {
                log.warn("订单 {} 暂无明细，库存扣减跳过。请先插入 order_detail 数据。", message.getOrderId());
            } else {
                for (OrderDetail detail : details) {
                    if (detail.getDishId() == null || detail.getNumber() == null || detail.getNumber() <= 0) {
                        continue;
                    }
                    int rows = inventoryMapper.deduct(detail.getDishId(), detail.getNumber());
                    if (rows > 0) {
                        log.info("订单 {} 扣减菜品 {} 库存 {} 成功", message.getOrderId(),
                                detail.getDishId(), detail.getNumber());
                    } else {
                        log.warn("订单 {} 菜品 {} 库存不足，扣减失败", message.getOrderId(), detail.getDishId());
                    }
                }
            }
            channel.basicAck(deliveryTag, false);
        } catch (Exception e) {
            log.error("库存扣减异常，deliveryTag={}", deliveryTag, e);
            retryOrDeadLetter(message, channel, deliveryTag, e);
        }
    }

    /**
     * 超过最大重试次数后拒绝消息并进入死信队列 order.failed.queue，
     * 避免 requeue=true 造成无限循环（PPT 第 57、59 页）。
     */
    private void retryOrDeadLetter(OrderMessage message, Channel channel, long deliveryTag, Exception e)
            throws IOException {
        int retryCount = message.getRetryCount() == null ? 0 : message.getRetryCount();
        if (retryCount < MAX_RETRY) {
            message.setRetryCount(retryCount + 1);
            rabbitTemplate.convertAndSend(RabbitMqConfig.ORDER_EXCHANGE,
                    RabbitMqConfig.ORDER_CREATE_ROUTING_KEY, message);
            channel.basicAck(deliveryTag, false);
            log.warn("订单消息已重新投递，第 {} 次重试", retryCount + 1);
        } else {
            channel.basicNack(deliveryTag, false, false);
            log.error("订单消息重试 {} 次仍失败，已进入死信队列 {}", MAX_RETRY,
                    RabbitMqConfig.BUSINESS_FAILED_QUEUE, e);
        }
    }
}
