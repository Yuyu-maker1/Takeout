package com.yu.takeout.converter;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;
import java.util.List;

import com.yu.takeout.entity.OrderDetail;
import com.yu.takeout.dto.OrderDetailSaveDTO;
import com.yu.takeout.dto.OrderDetailUpdateDTO;
import com.yu.takeout.vo.OrderDetailVO;

@Mapper(componentModel = "spring")
public interface OrderDetailConverter {

    OrderDetailConverter INSTANCE = Mappers.getMapper(OrderDetailConverter.class);

    OrderDetail toEntity(OrderDetailSaveDTO dto);

    void updateEntity(OrderDetailUpdateDTO dto, @MappingTarget OrderDetail entity);

    OrderDetailVO toVo(OrderDetail entity);

    List<OrderDetailVO> toVoList(List<OrderDetail> list);
}