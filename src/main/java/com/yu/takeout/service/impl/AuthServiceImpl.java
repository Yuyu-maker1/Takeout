package com.yu.takeout.service.impl;

import cn.dev33.satoken.SaManager;
import cn.dev33.satoken.secure.BCrypt;
import cn.dev33.satoken.secure.SaSecureUtil;
import cn.dev33.satoken.stp.StpUtil;
import com.yu.takeout.common.enums.CommonResponseEnum;
import com.yu.takeout.common.exception.BussinessException;
import com.yu.takeout.dto.LoginDTO;
import com.yu.takeout.dto.RegisterDTO;
import com.yu.takeout.entity.SysUser;
import com.yu.takeout.entity.SysUserRole;
import com.yu.takeout.mapper.SysRoleMapper;
import com.yu.takeout.mapper.SysUserMapper;
import com.yu.takeout.mapper.SysUserRoleMapper;
import com.yu.takeout.service.AuthService;
import com.yu.takeout.vo.LoginVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * Sa-Token 认证服务实现：
 * 账号密码由业务代码校验，Sa-Token 只负责登录态（PPT 第 11、23 页）。
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private static final long DEFAULT_USER_ROLE_ID = 2002L;

    private final SysUserMapper sysUserMapper;
    private final SysRoleMapper sysRoleMapper;
    private final SysUserRoleMapper userRoleMapper;

    @Override
    public LoginVO login(LoginDTO dto) {
        SysUser user = sysUserMapper.findByUserName(dto.getUsername());
        if (user == null || !matchesPassword(dto.getPassword(), user.getPassword())) {
            throw new BussinessException(CommonResponseEnum.BAD_USERNAME_OR_PASSWORD);
        }
        if (!Integer.valueOf(1).equals(user.getStatus())) {
            throw new BussinessException(CommonResponseEnum.FORBBIDEN_USER);
        }

        // PPT 核心：一行代码完成登录，Token 与 Session 写入 Redis
        StpUtil.login(user.getId());

        LoginVO vo = new LoginVO();
        vo.setTokenName(SaManager.getConfig().getTokenName());
        vo.setTokenValue(StpUtil.getTokenValue());
        vo.setToken(vo.getTokenValue());
        vo.setLoginId(StpUtil.getLoginId());
        vo.setUserId(user.getId());
        vo.setUsername(user.getUserName());
        vo.setRoles(StpUtil.getRoleList());
        vo.setPermissions(StpUtil.getPermissionList());
        log.info("用户 {} 登录成功，token={}", user.getUserName(), vo.getTokenValue());
        return vo;
    }

    /**
     * 兼容两种密码存储：
     * 1) PPT 要求 BCrypt（项目原有 admin 账号及 lab_init.sql 测试账号）
     * 2) 早期实验脚本里的 MD5，避免旧数据无法登录
     */
    private boolean matchesPassword(String raw, String stored) {
        if (raw == null || stored == null) {
            return false;
        }
        if (stored.startsWith("$2a$") || stored.startsWith("$2b$") || stored.startsWith("$2y$")) {
            return BCrypt.checkpw(raw, stored);
        }
        return SaSecureUtil.md5(raw).equalsIgnoreCase(stored);
    }

    @Override
    public void register(RegisterDTO dto) {
        if (sysUserMapper.findByUserName(dto.getUsername()) != null) {
            throw new BussinessException(CommonResponseEnum.REGISTER_USER_EXIST);
        }

        SysUser user = new SysUser();
        user.setUserName(dto.getUsername());
        // PPT 第 22 页：密码必须加密（BCrypt），不能明文存储
        user.setPassword(BCrypt.hashpw(dto.getPassword()));
        user.setName(dto.getName() == null ? dto.getUsername() : dto.getName());
        user.setStatus(1);
        sysUserMapper.insert(user);

        // 新注册用户默认分配普通用户角色，拥有 user:list 查询权限
        try {
            SysUserRole userRole = new SysUserRole();
            userRole.setUserId(user.getId());
            userRole.setRoleId(DEFAULT_USER_ROLE_ID);
            userRoleMapper.insert(userRole);
        } catch (Exception e) {
            log.warn("注册用户 {} 分配默认角色失败，请先执行 lab_init.sql", dto.getUsername(), e);
        }
        log.info("用户 {} 注册成功", dto.getUsername());
    }

    @Override
    public void logout() {
        StpUtil.logout();
    }

    @Override
    public void kickout(Long userId) {
        StpUtil.kickout(userId);
        log.info("已强制用户 {} 下线", userId);
    }

    @Override
    public void putSession(String key, String value) {
        StpUtil.getSession().set(key, value);
    }

    @Override
    public Map<String, Object> getSession() {
        Map<String, Object> result = new HashMap<>();
        result.put("loginId", StpUtil.getLoginId());
        result.put("sessionId", StpUtil.getSession().getId());
        Set<String> keys = StpUtil.getSession().keys();
        for (String key : keys) {
            result.put(key, StpUtil.getSession().get(key));
        }
        return result;
    }
}
