package com.yu.takeout.mq;

import com.rabbitmq.client.Channel;
import com.yu.takeout.config.RabbitMqConfig;
import com.yu.takeout.entity.OrderDetail;
import com.yu.takeout.entity.Orders;
import com.yu.takeout.mapper.DishInventoryMapper;
import com.yu.takeout.mapper.OrderDetailMapper;
import com.yu.takeout.mapper.OrdersMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 死信队列消费者：TTL 到期后自动取消未支付订单并恢复库存。
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class OrderTimeoutConsumer {

    private static final int STATUS_WAIT_PAY = 1;
    private static final int STATUS_CANCELLED = 5;

    private final OrdersMapper ordersMapper;
    private final OrderDetailMapper orderDetailMapper;
    private final DishInventoryMapper inventoryMapper;

    @RabbitListener(queues = RabbitMqConfig.ORDER_CANCEL_QUEUE,
            containerFactory = "rabbitListenerContainerFactory")
    public void handle(OrderMessage message, Message amqpMessage, Channel channel) throws IOException {
        long deliveryTag = amqpMessage.getMessageProperties().getDeliveryTag();
        try {
            Orders order = ordersMapper.selectOneById(message.getOrderId());
            if (order == null) {
                log.warn("延迟消息对应订单 {} 不存在，直接确认", message.getOrderId());
                channel.basicAck(deliveryTag, false);
                return;
            }

            // 幂等判断：只有待付款订单才取消，避免重复消费造成误操作
            if (order.getStatus() != null && order.getStatus() == STATUS_WAIT_PAY) {
                order.setStatus(STATUS_CANCELLED);
                order.setUpdateTime(LocalDateTime.now());
                ordersMapper.update(order, true);

                List<OrderDetail> details = orderDetailMapper.selectByOrderId(order.getId());
                if (details != null) {
                    for (OrderDetail detail : details) {
                        if (detail.getDishId() != null && detail.getNumber() != null && detail.getNumber() > 0) {
                            inventoryMapper.restore(detail.getDishId(), detail.getNumber());
                        }
                    }
                }
                log.info("订单 {} 超时未支付，已自动取消并恢复库存", order.getId());
            } else {
                log.info("订单 {} 当前状态={}，无需取消", order.getId(), order.getStatus());
            }

            channel.basicAck(deliveryTag, false);
        } catch (Exception e) {
            log.error("订单超时取消异常，消息拒绝且不重新入队，deliveryTag={}", deliveryTag, e);
            channel.basicNack(deliveryTag, false, false);
        }
    }
}
