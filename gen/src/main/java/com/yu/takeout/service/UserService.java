package com.yu.takeout.service;

import com.mybatisflex.core.service.IService;
import com.mybatisflex.core.paginate.Page;
import com.yu.takeout.entity.User;
import com.yu.takeout.dto.UserSaveDTO;
import com.yu.takeout.dto.UserUpdateDTO;
import com.yu.takeout.dto.UserQueryDTO;
import com.yu.takeout.vo.UserVO;

public interface UserService extends IService<User> {

    Long save(UserSaveDTO dto);
    Boolean update(UserUpdateDTO dto);
    UserVO detail(Long id);
    Page<UserVO> page(UserQueryDTO qo);
}