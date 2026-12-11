package com.yu.takeout.mapper;

import com.mybatisflex.core.BaseMapper;
import com.yu.takeout.entity.SysRolePermission;
import org.apache.ibatis.annotations.Mapper;

/**
 * 角色权限关联 Mapper
 */
@Mapper
public interface SysRolePermissionMapper extends BaseMapper<SysRolePermission> {
}
