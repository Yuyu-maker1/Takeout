package com.yu.takeout.config;

import cn.dev33.satoken.stp.StpInterface;
import com.yu.takeout.mapper.SysPermissionMapper;
import com.yu.takeout.mapper.SysRoleMapper;
import com.yu.takeout.mapper.SysUserRoleMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

/**
 * 从数据库动态加载角色与权限，替代硬编码权限字符串。
 */
@Component
@RequiredArgsConstructor
public class StpInterfaceImpl implements StpInterface {

    private final SysUserRoleMapper userRoleMapper;
    private final SysPermissionMapper permissionMapper;
    private final SysRoleMapper roleMapper;

    @Override
    public List<String> getPermissionList(Object loginId, String loginType) {
        Long userId = Long.valueOf(loginId.toString());
        List<Long> roleIds = userRoleMapper.selectRoleIdsByUserId(userId);
        if (roleIds == null || roleIds.isEmpty()) {
            return Collections.emptyList();
        }
        List<String> permissions = permissionMapper.selectPermissionCodesByRoleIds(roleIds);
        return permissions == null ? Collections.emptyList() : permissions;
    }

    @Override
    public List<String> getRoleList(Object loginId, String loginType) {
        Long userId = Long.valueOf(loginId.toString());
        List<String> roles = roleMapper.selectRoleCodesByUserId(userId);
        return roles == null ? Collections.emptyList() : roles;
    }
}
