package com.yu.takeout.mapper;

import com.mybatisflex.core.BaseMapper;
import com.yu.takeout.entity.AddressBook;
import org.apache.ibatis.annotations.Mapper;

/**
 * 地址管理 Mapper
 * @author Yu
 * @since 1.0.0
 */
@Mapper
public interface AddressBookMapper extends BaseMapper<AddressBook> {

}