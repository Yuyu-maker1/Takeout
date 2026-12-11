package com.yu.takeout.service;

import com.mybatisflex.core.service.IService;
import com.mybatisflex.core.paginate.Page;
import com.yu.takeout.entity.Orders;
import com.yu.takeout.dto.OrdersSaveDTO;
import com.yu.takeout.dto.OrdersUpdateDTO;
import com.yu.takeout.dto.OrdersQueryDTO;
import com.yu.takeout.vo.OrdersVO;

public interface OrdersService extends IService<Orders> {

    Long save(OrdersSaveDTO dto);
    Boolean pay(Long id);
    Boolean update(OrdersUpdateDTO dto);
    OrdersVO detail(Long id);
    Page<OrdersVO> page(OrdersQueryDTO qo);
}