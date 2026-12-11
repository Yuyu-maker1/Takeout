package com.yu.takeout.converter;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;
import java.util.List;

import com.yu.takeout.entity.SysUser;
import com.yu.takeout.dto.SysUserSaveDTO;
import com.yu.takeout.dto.SysUserUpdateDTO;
import com.yu.takeout.vo.SysUserVO;

@Mapper(componentModel = "spring")
public interface SysUserConverter {

    SysUserConverter INSTANCE = Mappers.getMapper(SysUserConverter.class);

    SysUser toEntity(SysUserSaveDTO dto);

    void updateEntity(SysUserUpdateDTO dto, @MappingTarget SysUser entity);

    SysUserVO toVo(SysUser entity);

    List<SysUserVO> toVoList(List<SysUser> list);
}