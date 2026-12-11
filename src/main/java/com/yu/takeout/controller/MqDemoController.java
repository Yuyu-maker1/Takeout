package com.yu.takeout.controller;

import com.yu.takeout.common.ResultVo;
import com.yu.takeout.mq.OrderMessageProducer;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * RabbitMQ 五种模式 + 死信演示接口（对应 PPT 第 7 章）
 */
@RestController
@RequestMapping("/mq")
@RequiredArgsConstructor
@Tag(name = "RabbitMQ 模式演示")
public class MqDemoController {

    private final OrderMessageProducer producer;

    @PostMapping("/simple")
    @Operation(summary = "模式一：简单队列（默认交换机）")
    public ResultVo<Void> simple(@RequestParam(defaultValue = "hello simple queue") String message) {
        producer.sendSimple(message);
        return ResultVo.success();
    }

    @PostMapping("/work")
    @Operation(summary = "模式二：工作队列（两个消费者竞争，可连续调用观察轮询）")
    public ResultVo<Void> work(@RequestParam(defaultValue = "hello work queue") String message) {
        producer.sendWork(message);
        return ResultVo.success();
    }

    @PostMapping("/fanout")
    @Operation(summary = "模式三：Fanout 广播（短信队列和库存队列各收一份）")
    public ResultVo<Void> fanout(@RequestParam(defaultValue = "order.created broadcast") String message) {
        producer.sendFanout(message);
        return ResultVo.success();
    }

    @PostMapping("/direct")
    @Operation(summary = "模式四：Direct 精准路由，routingKey=order.paid 或 order.refund")
    public ResultVo<Void> direct(@RequestParam(defaultValue = "order.paid") String routingKey,
                                 @RequestParam(defaultValue = "direct message") String message) {
        producer.sendDirect(routingKey, message);
        return ResultVo.success();
    }

    @PostMapping("/topic")
    @Operation(summary = "模式五：Topic 通配符，order.created / order.paid / order.error")
    public ResultVo<Void> topic(@RequestParam(defaultValue = "order.paid") String routingKey,
                                @RequestParam(defaultValue = "topic message") String message) {
        producer.sendTopic(routingKey, message);
        return ResultVo.success();
    }

    @PostMapping("/fail")
    @Operation(summary = "失败演示：消息含 FAIL，重试 3 次后进入死信队列")
    public ResultVo<Void> fail(@RequestParam(defaultValue = "FAIL demo message") String message) {
        producer.sendFailDemo(message);
        return ResultVo.success();
    }
}
