package com.yu.takeout.mq;

import com.rabbitmq.client.Channel;
import com.yu.takeout.config.RabbitMqConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.io.IOException;

/**
 * PPT 第 7 章五种消息模式的消费者演示：
 * 简单队列、工作队列、Fanout、Direct、Topic，以及失败重试→死信队列。
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DemoMqConsumer {

    private static final int MAX_RETRY = 3;

    private final RabbitTemplate rabbitTemplate;

    // ---------- 模式一：简单队列 ----------
    @RabbitListener(queues = RabbitMqConfig.SIMPLE_QUEUE, containerFactory = "rabbitListenerContainerFactory")
    public void simple(String message, Message amqp, Channel channel) throws IOException {
        handle("简单队列", message, amqp, channel);
    }

    // ---------- 模式二：工作队列（两个消费者竞争同一队列，prefetch=1） ----------
    @RabbitListener(queues = RabbitMqConfig.WORK_QUEUE, containerFactory = "rabbitListenerContainerFactory")
    public void workA(String message, Message amqp, Channel channel) throws IOException {
        handle("工作队列-消费者A", message, amqp, channel);
    }

    @RabbitListener(queues = RabbitMqConfig.WORK_QUEUE, containerFactory = "rabbitListenerContainerFactory")
    public void workB(String message, Message amqp, Channel channel) throws IOException {
        handle("工作队列-消费者B", message, amqp, channel);
    }

    // ---------- 模式三：Fanout 广播（绑定队列各收一份） ----------
    @RabbitListener(queues = RabbitMqConfig.FANOUT_SMS_QUEUE, containerFactory = "rabbitListenerContainerFactory")
    public void fanoutSms(String message, Message amqp, Channel channel) throws IOException {
        handle("Fanout-短信队列", message, amqp, channel);
    }

    @RabbitListener(queues = RabbitMqConfig.FANOUT_STOCK_QUEUE, containerFactory = "rabbitListenerContainerFactory")
    public void fanoutStock(String message, Message amqp, Channel channel) throws IOException {
        handle("Fanout-库存队列", message, amqp, channel);
    }

    // ---------- 模式四：Direct 精准路由 ----------
    @RabbitListener(queues = RabbitMqConfig.DIRECT_PAID_QUEUE, containerFactory = "rabbitListenerContainerFactory")
    public void directPaid(String message, Message amqp, Channel channel) throws IOException {
        handle("Direct-支付队列", message, amqp, channel);
    }

    @RabbitListener(queues = RabbitMqConfig.DIRECT_REFUND_QUEUE, containerFactory = "rabbitListenerContainerFactory")
    public void directRefund(String message, Message amqp, Channel channel) throws IOException {
        handle("Direct-退款队列", message, amqp, channel);
    }

    // ---------- 模式五：Topic 通配符 ----------
    @RabbitListener(queues = RabbitMqConfig.TOPIC_RIDER_QUEUE, containerFactory = "rabbitListenerContainerFactory")
    public void topicRider(String message, Message amqp, Channel channel) throws IOException {
        handle("Topic-骑手(order.#)", message, amqp, channel);
    }

    @RabbitListener(queues = RabbitMqConfig.TOPIC_MERCHANT_QUEUE, containerFactory = "rabbitListenerContainerFactory")
    public void topicMerchant(String message, Message amqp, Channel channel) throws IOException {
        handle("Topic-商家(order.paid)", message, amqp, channel);
    }

    @RabbitListener(queues = RabbitMqConfig.TOPIC_SERVICE_QUEUE, containerFactory = "rabbitListenerContainerFactory")
    public void topicService(String message, Message amqp, Channel channel) throws IOException {
        handle("Topic-客服告警(order.error)", message, amqp, channel);
    }

    @RabbitListener(queues = RabbitMqConfig.TOPIC_STATS_QUEUE, containerFactory = "rabbitListenerContainerFactory")
    public void topicStats(String message, Message amqp, Channel channel) throws IOException {
        handle("Topic-数据统计(order.#)", message, amqp, channel);
    }

    /**
     * 失败演示：消息内容含 FAIL 时模拟处理失败，重试 3 次后进入死信队列。
     */
    @RabbitListener(queues = RabbitMqConfig.DEMO_FAIL_QUEUE, containerFactory = "rabbitListenerContainerFactory")
    public void failDemo(String message, Message amqp, Channel channel) throws IOException {
        long tag = amqp.getMessageProperties().getDeliveryTag();
        // 重试次数写在消息体尾部，避免不同版本消息头传递差异
        String content = message == null ? "" : message;
        int retryCount = 0;
        int marker = content.lastIndexOf("|retry=");
        if (marker >= 0) {
            try {
                retryCount = Integer.parseInt(content.substring(marker + 7));
            } catch (NumberFormatException ignored) {
                retryCount = 0;
            }
            content = content.substring(0, marker);
        }

        try {
            if (content.contains("FAIL")) {
                throw new IllegalStateException("模拟消费者处理失败：" + content);
            }
            log.info("失败演示队列处理成功：{}", content);
            channel.basicAck(tag, false);
        } catch (Exception e) {
            if (retryCount < MAX_RETRY) {
                int next = retryCount + 1;
                rabbitTemplate.convertAndSend(RabbitMqConfig.DEMO_FAIL_QUEUE,
                        (Object) (content + "|retry=" + next));
                channel.basicAck(tag, false);
                log.warn("失败演示消息第 {} 次重试", next);
            } else {
                channel.basicNack(tag, false, false);
                log.error("失败演示消息重试 3 次后进入死信队列 {}", RabbitMqConfig.DEMO_DLQ_QUEUE);
            }
        }
    }

    /**
     * 死信队列消费者：人工兜底处理。
     */
    @RabbitListener(queues = RabbitMqConfig.DEMO_DLQ_QUEUE, containerFactory = "rabbitListenerContainerFactory")
    public void deadLetter(String message, Message amqp, Channel channel) throws IOException {
        handle("死信队列(人工兜底)", message, amqp, channel);
    }

    private void handle(String label, String message, Message amqp, Channel channel) throws IOException {
        long tag = amqp.getMessageProperties().getDeliveryTag();
        try {
            log.info("{} 收到消息：{}", label, message);
            channel.basicAck(tag, false);
        } catch (Exception e) {
            log.error("{} 处理失败，消息进入死信兜底", label, e);
            channel.basicNack(tag, false, false);
        }
    }
}
