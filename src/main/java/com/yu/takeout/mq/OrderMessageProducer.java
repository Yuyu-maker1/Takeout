package com.yu.takeout.mq;

import com.yu.takeout.config.RabbitMqConfig;
import com.yu.takeout.entity.Orders;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * 消息生产者：订单业务消息 + PPT 五种模式演示消息。
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class OrderMessageProducer {

    private final RabbitTemplate rabbitTemplate;

    private CorrelationData correlation(String prefix, Object id) {
        return new CorrelationData(prefix + "-" + id + "-" + UUID.randomUUID().toString().substring(0, 8));
    }

    // ---------- 订单业务 ----------
    public void sendOrderCreated(Orders order) {
        OrderMessage message = new OrderMessage(
                order.getId(),
                order.getNumber(),
                order.getAmount(),
                LocalDateTime.now(),
                "ORDER_CREATED");

        // 1. 异步解耦：库存服务监听该队列扣减库存
        rabbitTemplate.convertAndSend(
                RabbitMqConfig.ORDER_EXCHANGE,
                RabbitMqConfig.ORDER_CREATE_ROUTING_KEY,
                message,
                correlation("order-create", order.getId()));

        // 2. 延迟队列：30 分钟未支付自动取消订单
        rabbitTemplate.convertAndSend(
                RabbitMqConfig.ORDER_DELAY_EXCHANGE,
                RabbitMqConfig.ORDER_DELAY_ROUTING_KEY,
                message,
                correlation("order-delay", order.getId()));

        // 3. PPT Topic 模式：订单全生命周期事件，order.created 由骑手/统计队列接收
        rabbitTemplate.convertAndSend(
                RabbitMqConfig.TOPIC_EXCHANGE,
                "order.created",
                "订单 " + order.getId() + " 已创建",
                correlation("order-topic", order.getId()));

        log.info("订单 {} 消息已发送：库存队列 + 延迟队列 + Topic 订单事件", order.getId());
    }

    /**
     * 支付成功事件：PPT Topic 示例 order.paid，商家队列精确接收。
     */
    public void sendOrderPaid(Orders order) {
        rabbitTemplate.convertAndSend(
                RabbitMqConfig.TOPIC_EXCHANGE,
                "order.paid",
                "订单 " + order.getId() + " 支付成功",
                correlation("order-paid", order.getId()));
        log.info("订单 {} 已发送 order.paid 事件", order.getId());
    }

    // ---------- PPT 五种模式演示接口 ----------
    public void sendSimple(String content) {
        rabbitTemplate.convertAndSend(RabbitMqConfig.SIMPLE_QUEUE, (Object) content, correlation("simple", content));
    }

    public void sendWork(String content) {
        rabbitTemplate.convertAndSend(RabbitMqConfig.WORK_QUEUE, (Object) content, correlation("work", content));
    }

    public void sendFanout(String content) {
        rabbitTemplate.convertAndSend(RabbitMqConfig.FANOUT_EXCHANGE, "", content, correlation("fanout", content));
    }

    public void sendDirect(String routingKey, String content) {
        rabbitTemplate.convertAndSend(RabbitMqConfig.DIRECT_EXCHANGE, routingKey, content,
                correlation("direct", routingKey));
    }

    public void sendTopic(String routingKey, String content) {
        rabbitTemplate.convertAndSend(RabbitMqConfig.TOPIC_EXCHANGE, routingKey, content,
                correlation("topic", routingKey));
    }

    public void sendFailDemo(String content) {
        rabbitTemplate.convertAndSend(RabbitMqConfig.DEMO_FAIL_QUEUE, (Object) content, correlation("fail", content));
    }
}
