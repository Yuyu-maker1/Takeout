package com.yu.takeout.converter;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;
import java.util.List;

import com.yu.takeout.entity.Orders;
import com.yu.takeout.dto.OrdersSaveDTO;
import com.yu.takeout.dto.OrdersUpdateDTO;
import com.yu.takeout.vo.OrdersVO;

@Mapper(componentModel = "spring")
public interface OrdersConverter {

    OrdersConverter INSTANCE = Mappers.getMapper(OrdersConverter.class);

    Orders toEntity(OrdersSaveDTO dto);

    void updateEntity(OrdersUpdateDTO dto, @MappingTarget Orders entity);

    OrdersVO toVo(Orders entity);

    List<OrdersVO> toVoList(List<Orders> list);
}