package com.yu.takeout.converter;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;
import java.util.List;

import com.yu.takeout.entity.Category;
import com.yu.takeout.dto.CategorySaveDTO;
import com.yu.takeout.dto.CategoryUpdateDTO;
import com.yu.takeout.vo.CategoryVO;

@Mapper(componentModel = "spring")
public interface CategoryConverter {

    CategoryConverter INSTANCE = Mappers.getMapper(CategoryConverter.class);

    Category toEntity(CategorySaveDTO dto);

    void updateEntity(CategoryUpdateDTO dto, @MappingTarget Category entity);

    CategoryVO toVo(Category entity);

    List<CategoryVO> toVoList(List<Category> list);
}