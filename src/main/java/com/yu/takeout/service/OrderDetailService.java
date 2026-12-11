package com.yu.takeout.service;

import com.mybatisflex.core.service.IService;
import com.mybatisflex.core.paginate.Page;
import com.yu.takeout.entity.OrderDetail;
import com.yu.takeout.dto.OrderDetailSaveDTO;
import com.yu.takeout.dto.OrderDetailUpdateDTO;
import com.yu.takeout.dto.OrderDetailQueryDTO;
import com.yu.takeout.vo.OrderDetailVO;

public interface OrderDetailService extends IService<OrderDetail> {

    Long save(OrderDetailSaveDTO dto);
    Boolean update(OrderDetailUpdateDTO dto);
    OrderDetailVO detail(Long id);
    Page<OrderDetailVO> page(OrderDetailQueryDTO qo);
}