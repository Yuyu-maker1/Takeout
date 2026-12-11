package com.yu.takeout.converter;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;
import java.util.List;

import com.yu.takeout.entity.Dish;
import com.yu.takeout.dto.DishSaveDTO;
import com.yu.takeout.dto.DishUpdateDTO;
import com.yu.takeout.vo.DishVO;

@Mapper(componentModel = "spring")
public interface DishConverter {

    DishConverter INSTANCE = Mappers.getMapper(DishConverter.class);

    Dish toEntity(DishSaveDTO dto);

    void updateEntity(DishUpdateDTO dto, @MappingTarget Dish entity);

    DishVO toVo(Dish entity);

    List<DishVO> toVoList(List<Dish> list);
}