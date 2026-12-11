package com.yu.takeout.converter;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;
import java.util.List;

import com.yu.takeout.entity.AddressBook;
import com.yu.takeout.dto.AddressBookSaveDTO;
import com.yu.takeout.dto.AddressBookUpdateDTO;
import com.yu.takeout.vo.AddressBookVO;

@Mapper(componentModel = "spring")
public interface AddressBookConverter {

    AddressBookConverter INSTANCE = Mappers.getMapper(AddressBookConverter.class);

    AddressBook toEntity(AddressBookSaveDTO dto);

    void updateEntity(AddressBookUpdateDTO dto, @MappingTarget AddressBook entity);

    AddressBookVO toVo(AddressBook entity);

    List<AddressBookVO> toVoList(List<AddressBook> list);
}