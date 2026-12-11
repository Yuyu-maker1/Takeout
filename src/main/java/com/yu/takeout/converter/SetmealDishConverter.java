package com.yu.takeout.converter;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;
import java.util.List;

import com.yu.takeout.entity.SetmealDish;
import com.yu.takeout.dto.SetmealDishSaveDTO;
import com.yu.takeout.dto.SetmealDishUpdateDTO;
import com.yu.takeout.vo.SetmealDishVO;

@Mapper(componentModel = "spring")
public interface SetmealDishConverter {

    SetmealDishConverter INSTANCE = Mappers.getMapper(SetmealDishConverter.class);

    SetmealDish toEntity(SetmealDishSaveDTO dto);

    void updateEntity(SetmealDishUpdateDTO dto, @MappingTarget SetmealDish entity);

    SetmealDishVO toVo(SetmealDish entity);

    List<SetmealDishVO> toVoList(List<SetmealDish> list);
}