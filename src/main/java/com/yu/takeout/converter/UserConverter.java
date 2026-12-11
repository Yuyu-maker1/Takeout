package com.yu.takeout.converter;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;
import java.util.List;

import com.yu.takeout.entity.User;
import com.yu.takeout.dto.UserSaveDTO;
import com.yu.takeout.dto.UserUpdateDTO;
import com.yu.takeout.vo.UserVO;

@Mapper(componentModel = "spring")
public interface UserConverter {

    UserConverter INSTANCE = Mappers.getMapper(UserConverter.class);

    User toEntity(UserSaveDTO dto);

    void updateEntity(UserUpdateDTO dto, @MappingTarget User entity);

    UserVO toVo(User entity);

    List<UserVO> toVoList(List<User> list);
}