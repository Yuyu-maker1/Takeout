package com.yu.takeout.service.impl;

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yu.takeout.mapper.OrdersMapper;
import com.yu.takeout.service.OrdersService;
import com.yu.takeout.entity.Orders;
import com.yu.takeout.dto.OrdersSaveDTO;
import com.yu.takeout.dto.OrdersUpdateDTO;
import com.yu.takeout.dto.OrdersQueryDTO;
import com.yu.takeout.vo.OrdersVO;
import com.yu.takeout.converter.OrdersConverter;
import com.yu.takeout.mq.OrderMessageProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrdersServiceImpl extends ServiceImpl<OrdersMapper, Orders>
            implements OrdersService {

    private final OrdersConverter converter = OrdersConverter.INSTANCE;
    private final OrderMessageProducer orderMessageProducer;

    @Override
    public Long save(OrdersSaveDTO dto) {
        Orders e = converter.toEntity(dto);
        // createUser/updateUser 可在填充器或此处设值
        save(e);
        // 下单成功后发送消息：库存异步扣减 + 30 分钟未支付自动取消
        try {
            orderMessageProducer.sendOrderCreated(e);
        } catch (Exception ex) {
            // MQ 临时不可用时不影响订单落库，便于实验室环境演示
            log.error("订单 {} 消息发送失败，请检查 RabbitMQ 服务", e.getId(), ex);
        }
        return e.getId();
    }

    @Override
    public Boolean pay(Long id) {
        Orders order = getById(id);
        if (order == null) {
            return false;
        }
        order.setStatus(2); // 2=待派送
        order.setUpdateTime(java.time.LocalDateTime.now());
        boolean updated = updateById(order);
        if (updated) {
            // PPT Topic 场景：order.paid 只发给商家队列
            orderMessageProducer.sendOrderPaid(order);
        }
        return updated;
    }

    @Override
    public Boolean update(OrdersUpdateDTO dto) {
        Orders e = getById(dto.getId());
        if (e == null) return false;
        converter.updateEntity(dto, e);
        return updateById(e);
    }

    @Override
    public OrdersVO detail(Long id) {
        return converter.toVo(getById(id));
    }

    @Override
    public Page<OrdersVO> page(OrdersQueryDTO qo) {
        int pn = qo.getPageNumber() == null ? 1 : qo.getPageNumber();
        int ps = qo.getPageSize() == null ? 10 : qo.getPageSize();
        Page<Orders> page = new Page<>(pn, ps);

        QueryWrapper qw = QueryWrapper.create();
        // 关键字/业务条件在此补充，例如：
        // if (qo.getKeyword() != null && !qo.getKeyword().isBlank()) { ... }
        if (qo.getOrderBy() != null && !qo.getOrderBy().isBlank()) {
            qw.orderBy(qo.getOrderBy());
        } else {
            qw.orderBy("create_time desc");
        }

        Page<Orders> entPage = page(page, qw);
        Page<OrdersVO> voPage = new Page<>(entPage.getPageNumber(), entPage.getPageSize());
        voPage.setRecords(converter.toVoList(entPage.getRecords()));
        voPage.setTotalRow(entPage.getTotalRow());
        return voPage;
    }
}