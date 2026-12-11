package com.yu.takeout.converter;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;
import java.util.List;

import com.yu.takeout.entity.ShoppingCart;
import com.yu.takeout.dto.ShoppingCartSaveDTO;
import com.yu.takeout.dto.ShoppingCartUpdateDTO;
import com.yu.takeout.vo.ShoppingCartVO;

@Mapper(componentModel = "spring")
public interface ShoppingCartConverter {

    ShoppingCartConverter INSTANCE = Mappers.getMapper(ShoppingCartConverter.class);

    ShoppingCart toEntity(ShoppingCartSaveDTO dto);

    void updateEntity(ShoppingCartUpdateDTO dto, @MappingTarget ShoppingCart entity);

    ShoppingCartVO toVo(ShoppingCart entity);

    List<ShoppingCartVO> toVoList(List<ShoppingCart> list);
}