package com.yu.takeout.mapper;

import com.mybatisflex.core.BaseMapper;
import com.yu.takeout.entity.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户信息 Mapper
 * @author Yu
 * @since 1.0.0
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {

}