package com.yu.takeout.service;

import com.mybatisflex.core.service.IService;
import com.mybatisflex.core.paginate.Page;
import com.yu.takeout.entity.SysUser;
import com.yu.takeout.dto.SysUserSaveDTO;
import com.yu.takeout.dto.SysUserUpdateDTO;
import com.yu.takeout.dto.SysUserQueryDTO;
import com.yu.takeout.vo.SysUserVO;

public interface SysUserService extends IService<SysUser> {

    Long save(SysUserSaveDTO dto);
    Boolean update(SysUserUpdateDTO dto);
    SysUserVO detail(Long id);
    Page<SysUserVO> page(SysUserQueryDTO qo);
}