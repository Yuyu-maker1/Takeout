package com.yu.takeout.service;

import com.mybatisflex.core.service.IService;
import com.mybatisflex.core.paginate.Page;
import com.yu.takeout.entity.AddressBook;
import com.yu.takeout.dto.AddressBookSaveDTO;
import com.yu.takeout.dto.AddressBookUpdateDTO;
import com.yu.takeout.dto.AddressBookQueryDTO;
import com.yu.takeout.vo.AddressBookVO;

public interface AddressBookService extends IService<AddressBook> {

    Long save(AddressBookSaveDTO dto);
    Boolean update(AddressBookUpdateDTO dto);
    AddressBookVO detail(Long id);
    Page<AddressBookVO> page(AddressBookQueryDTO qo);
}