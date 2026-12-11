package com.yu.takeout.converter;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;
import java.util.List;

import com.yu.takeout.entity.DishFlavor;
import com.yu.takeout.dto.DishFlavorSaveDTO;
import com.yu.takeout.dto.DishFlavorUpdateDTO;
import com.yu.takeout.vo.DishFlavorVO;

@Mapper(componentModel = "spring")
public interface DishFlavorConverter {

    DishFlavorConverter INSTANCE = Mappers.getMapper(DishFlavorConverter.class);

    DishFlavor toEntity(DishFlavorSaveDTO dto);

    void updateEntity(DishFlavorUpdateDTO dto, @MappingTarget DishFlavor entity);

    DishFlavorVO toVo(DishFlavor entity);

    List<DishFlavorVO> toVoList(List<DishFlavor> list);
}