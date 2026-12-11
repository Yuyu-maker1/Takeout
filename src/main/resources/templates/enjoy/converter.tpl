package #(basePackage).converter;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;
import java.util.List;

import #(basePackage).entity.#(entityName);
import #(basePackage).dto.#(entityName)SaveDTO;
import #(basePackage).dto.#(entityName)UpdateDTO;
import #(basePackage).vo.#(entityName)VO;

@Mapper(componentModel = "spring")
public interface #(entityName)Converter {

    #(entityName)Converter INSTANCE = Mappers.getMapper(#(entityName)Converter.class);

    #(entityName) toEntity(#(entityName)SaveDTO dto);

    void updateEntity(#(entityName)UpdateDTO dto, @MappingTarget #(entityName) entity);

    #(entityName)VO toVo(#(entityName) entity);

    List<#(entityName)VO> toVoList(List<#(entityName)> list);
}