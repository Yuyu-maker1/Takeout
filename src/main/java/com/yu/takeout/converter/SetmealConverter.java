package com.yu.takeout.converter;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;
import java.util.List;

import com.yu.takeout.entity.Setmeal;
import com.yu.takeout.dto.SetmealSaveDTO;
import com.yu.takeout.dto.SetmealUpdateDTO;
import com.yu.takeout.vo.SetmealVO;

@Mapper(componentModel = "spring")
public interface SetmealConverter {

    SetmealConverter INSTANCE = Mappers.getMapper(SetmealConverter.class);

    Setmeal toEntity(SetmealSaveDTO dto);

    void updateEntity(SetmealUpdateDTO dto, @MappingTarget Setmeal entity);

    SetmealVO toVo(Setmeal entity);

    List<SetmealVO> toVoList(List<Setmeal> list);
}