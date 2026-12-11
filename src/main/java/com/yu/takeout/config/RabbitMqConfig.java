package com.yu.takeout.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.AcknowledgeMode;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.FanoutExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.CachingConnectionFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * RabbitMQ 配置（对照 PPT 第 7 章）：
 * 简单队列 / 工作队列 / Fanout / Direct / Topic / 手动 ACK / 持久化 /
 * Confirm+Return / 死信队列 / TTL 延迟关单。
 */
@Slf4j
@Configuration
public class RabbitMqConfig {

    // ---------- 业务订单链路 ----------
    public static final String ORDER_EXCHANGE = "order.exchange";
    public static final String ORDER_CREATE_ROUTING_KEY = "order.create";
    public static final String INVENTORY_QUEUE = "inventory.queue";

    public static final String ORDER_DELAY_EXCHANGE = "order.delay.exchange";
    public static final String ORDER_DELAY_ROUTING_KEY = "order.delay";
    public static final String ORDER_DELAY_QUEUE = "order.delay.queue";

    public static final String ORDER_DLX_EXCHANGE = "order.dlx.exchange";
    public static final String ORDER_CANCEL_ROUTING_KEY = "order.cancel";
    public static final String ORDER_CANCEL_QUEUE = "order.cancel.queue";

    /** 业务失败消息死信交换机（PPT 第 74 页：NACK + requeue=false 进入 DLX） */
    public static final String BUSINESS_DLX_EXCHANGE = "order.business.dlx.exchange";
    public static final String BUSINESS_FAILED_QUEUE = "order.failed.queue";
    public static final String BUSINESS_FAILED_ROUTING_KEY = "order.failed";

    // ---------- PPT 五种模式演示 ----------
    public static final String SIMPLE_QUEUE = "simple.queue.order";
    public static final String WORK_QUEUE = "work.queue.order";

    public static final String FANOUT_EXCHANGE = "order.fanout";
    public static final String FANOUT_SMS_QUEUE = "fanout.sms.queue";
    public static final String FANOUT_STOCK_QUEUE = "fanout.stock.queue";

    public static final String DIRECT_EXCHANGE = "order.direct";
    public static final String DIRECT_PAID_QUEUE = "direct.paid.queue";
    public static final String DIRECT_REFUND_QUEUE = "direct.refund.queue";
    public static final String DIRECT_PAID_KEY = "order.paid";
    public static final String DIRECT_REFUND_KEY = "order.refund";

    public static final String TOPIC_EXCHANGE = "order.topic";
    public static final String TOPIC_RIDER_QUEUE = "topic.rider.queue";
    public static final String TOPIC_MERCHANT_QUEUE = "topic.merchant.queue";
    public static final String TOPIC_SERVICE_QUEUE = "topic.service.queue";
    public static final String TOPIC_STATS_QUEUE = "topic.stats.queue";

    /** 演示：消费失败重试 3 次后进入死信队列 */
    public static final String DEMO_FAIL_QUEUE = "demo.fail.queue";
    public static final String DEMO_DLX_EXCHANGE = "demo.dlx.exchange";
    public static final String DEMO_DLQ_QUEUE = "demo.dlq.queue";
    public static final String DEMO_DLX_KEY = "demo.failed";

    /** 订单超时时间：30 分钟。演示时可将此值临时改为 10000（10 秒）观察死信队列效果。 */
    public static final int ORDER_DELAY_TTL_MS = 30 * 60 * 1000;

    @Bean
    public ConnectionFactory rabbitConnectionFactory(
            @Value("${spring.rabbitmq.host:localhost}") String host,
            @Value("${spring.rabbitmq.port:5672}") int port,
            @Value("${spring.rabbitmq.username:guest}") String username,
            @Value("${spring.rabbitmq.password:guest}") String password,
            @Value("${spring.rabbitmq.virtual-host:/}") String virtualHost) {
        CachingConnectionFactory factory = new CachingConnectionFactory(host, port);
        factory.setUsername(username);
        factory.setPassword(password);
        factory.setVirtualHost(virtualHost);
        // PPT：CORRELATED 确认消息到达 Broker，returns 发现路由失败
        factory.setPublisherConfirmType(CachingConnectionFactory.ConfirmType.CORRELATED);
        factory.setPublisherReturns(true);
        return factory;
    }

    @Bean
    public JacksonJsonMessageConverter jackson2JsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory,
                                         JacksonJsonMessageConverter converter) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(converter);
        template.setMandatory(true);
        template.setConfirmCallback((correlationData, ack, cause) -> {
            String id = correlationData == null ? "unknown" : correlationData.getId();
            if (ack) {
                log.info("Confirm ack：消息已到达交换机，correlationId={}", id);
            } else {
                log.error("Confirm nack：消息未到达交换机，correlationId={}，原因={}", id, cause);
            }
        });
        template.setReturnsCallback(returned -> log.error(
                "Return 回调：消息无法路由到队列，exchange={}, routingKey={}, reply={}",
                returned.getExchange(), returned.getRoutingKey(), returned.getReplyText()));
        return template;
    }

    @Bean
    public SimpleRabbitListenerContainerFactory rabbitListenerContainerFactory(
            ConnectionFactory connectionFactory, JacksonJsonMessageConverter converter) {
        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        factory.setConnectionFactory(connectionFactory);
        factory.setMessageConverter(converter);
        // PPT：核心业务手动 ACK，prefetch=1 能者多劳
        factory.setAcknowledgeMode(AcknowledgeMode.MANUAL);
        factory.setPrefetchCount(1);
        factory.setDefaultRequeueRejected(false);
        return factory;
    }

    // ---------- 业务订单：Direct 交换机 + 库存队列（持久化 + 死信兜底） ----------
    @Bean
    public DirectExchange orderExchange() {
        return new DirectExchange(ORDER_EXCHANGE, true, false);
    }

    @Bean
    public Queue inventoryQueue() {
        return QueueBuilder.durable(INVENTORY_QUEUE)
                .withArgument("x-dead-letter-exchange", BUSINESS_DLX_EXCHANGE)
                .withArgument("x-dead-letter-routing-key", BUSINESS_FAILED_ROUTING_KEY)
                .build();
    }

    @Bean
    public Binding inventoryBinding() {
        return BindingBuilder.bind(inventoryQueue()).to(orderExchange()).with(ORDER_CREATE_ROUTING_KEY);
    }

    @Bean
    public DirectExchange businessDlxExchange() {
        return new DirectExchange(BUSINESS_DLX_EXCHANGE, true, false);
    }

    @Bean
    public Queue businessFailedQueue() {
        return QueueBuilder.durable(BUSINESS_FAILED_QUEUE).build();
    }

    @Bean
    public Binding businessFailedBinding() {
        return BindingBuilder.bind(businessFailedQueue())
                .to(businessDlxExchange()).with(BUSINESS_FAILED_ROUTING_KEY);
    }

    // ---------- TTL 延迟队列 + 死信交换机：30 分钟自动关单 ----------
    @Bean
    public DirectExchange orderDelayExchange() {
        return new DirectExchange(ORDER_DELAY_EXCHANGE, true, false);
    }

    @Bean
    public Queue orderDelayQueue() {
        return QueueBuilder.durable(ORDER_DELAY_QUEUE)
                .withArgument("x-dead-letter-exchange", ORDER_DLX_EXCHANGE)
                .withArgument("x-dead-letter-routing-key", ORDER_CANCEL_ROUTING_KEY)
                .withArgument("x-message-ttl", ORDER_DELAY_TTL_MS)
                .build();
    }

    @Bean
    public Binding orderDelayBinding() {
        return BindingBuilder.bind(orderDelayQueue()).to(orderDelayExchange()).with(ORDER_DELAY_ROUTING_KEY);
    }

    @Bean
    public DirectExchange orderDlxExchange() {
        return new DirectExchange(ORDER_DLX_EXCHANGE, true, false);
    }

    @Bean
    public Queue orderCancelQueue() {
        return QueueBuilder.durable(ORDER_CANCEL_QUEUE).build();
    }

    @Bean
    public Binding orderCancelBinding() {
        return BindingBuilder.bind(orderCancelQueue()).to(orderDlxExchange()).with(ORDER_CANCEL_ROUTING_KEY);
    }

    // ---------- 模式一：简单队列（默认交换机） ----------
    @Bean
    public Queue simpleQueue() {
        return QueueBuilder.durable(SIMPLE_QUEUE).build();
    }

    // ---------- 模式二：工作队列（两个消费者竞争，prefetch=1） ----------
    @Bean
    public Queue workQueue() {
        return QueueBuilder.durable(WORK_QUEUE).build();
    }

    // ---------- 模式三：Fanout 广播 ----------
    @Bean
    public FanoutExchange fanoutExchange() {
        return new FanoutExchange(FANOUT_EXCHANGE, true, false);
    }

    @Bean
    public Queue fanoutSmsQueue() {
        return QueueBuilder.durable(FANOUT_SMS_QUEUE).build();
    }

    @Bean
    public Queue fanoutStockQueue() {
        return QueueBuilder.durable(FANOUT_STOCK_QUEUE).build();
    }

    @Bean
    public Binding fanoutSmsBinding() {
        return BindingBuilder.bind(fanoutSmsQueue()).to(fanoutExchange());
    }

    @Bean
    public Binding fanoutStockBinding() {
        return BindingBuilder.bind(fanoutStockQueue()).to(fanoutExchange());
    }

    // ---------- 模式四：Direct 精准路由 ----------
    @Bean
    public DirectExchange directExchange() {
        return new DirectExchange(DIRECT_EXCHANGE, true, false);
    }

    @Bean
    public Queue directPaidQueue() {
        return QueueBuilder.durable(DIRECT_PAID_QUEUE).build();
    }

    @Bean
    public Queue directRefundQueue() {
        return QueueBuilder.durable(DIRECT_REFUND_QUEUE).build();
    }

    @Bean
    public Binding directPaidBinding() {
        return BindingBuilder.bind(directPaidQueue()).to(directExchange()).with(DIRECT_PAID_KEY);
    }

    @Bean
    public Binding directRefundBinding() {
        return BindingBuilder.bind(directRefundQueue()).to(directExchange()).with(DIRECT_REFUND_KEY);
    }

    // ---------- 模式五：Topic 通配符 ----------
    @Bean
    public TopicExchange topicExchange() {
        return new TopicExchange(TOPIC_EXCHANGE, true, false);
    }

    @Bean
    public Queue topicRiderQueue() {
        return QueueBuilder.durable(TOPIC_RIDER_QUEUE).build();
    }

    @Bean
    public Queue topicMerchantQueue() {
        return QueueBuilder.durable(TOPIC_MERCHANT_QUEUE).build();
    }

    @Bean
    public Queue topicServiceQueue() {
        return QueueBuilder.durable(TOPIC_SERVICE_QUEUE).build();
    }

    @Bean
    public Queue topicStatsQueue() {
        return QueueBuilder.durable(TOPIC_STATS_QUEUE).build();
    }

    @Bean
    public Binding topicRiderBinding() {
        return BindingBuilder.bind(topicRiderQueue()).to(topicExchange()).with("order.#");
    }

    @Bean
    public Binding topicMerchantBinding() {
        return BindingBuilder.bind(topicMerchantQueue()).to(topicExchange()).with("order.paid");
    }

    @Bean
    public Binding topicServiceBinding() {
        return BindingBuilder.bind(topicServiceQueue()).to(topicExchange()).with("order.error");
    }

    @Bean
    public Binding topicStatsBinding() {
        return BindingBuilder.bind(topicStatsQueue()).to(topicExchange()).with("order.#");
    }

    // ---------- 失败重试演示队列 + 死信 ----------
    @Bean
    public Queue demoFailQueue() {
        return QueueBuilder.durable(DEMO_FAIL_QUEUE)
                .withArgument("x-dead-letter-exchange", DEMO_DLX_EXCHANGE)
                .withArgument("x-dead-letter-routing-key", DEMO_DLX_KEY)
                .build();
    }

    @Bean
    public DirectExchange demoDlxExchange() {
        return new DirectExchange(DEMO_DLX_EXCHANGE, true, false);
    }

    @Bean
    public Queue demoDlqQueue() {
        return QueueBuilder.durable(DEMO_DLQ_QUEUE).build();
    }

    @Bean
    public Binding demoDlqBinding() {
        return BindingBuilder.bind(demoDlqQueue()).to(demoDlxExchange()).with(DEMO_DLX_KEY);
    }
}
