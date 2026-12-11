package com.yu.takeout.service;

import com.yu.takeout.dto.LoginDTO;
import com.yu.takeout.dto.RegisterDTO;
import com.yu.takeout.vo.LoginVO;

import java.util.Map;

/**
 * 认证服务
 */
public interface AuthService {

    /**
     * 登录并返回 Token（PPT 第三步）
     */
    LoginVO login(LoginDTO dto);

    /**
     * 注册账号，密码 BCrypt 加密后入库（PPT 前期准备）
     */
    void register(RegisterDTO dto);

    /**
     * 注销当前会话（PPT：StpUtil.logout）
     */
    void logout();

    /**
     * 强制指定用户下线（PPT：StpUtil.kickout）
     */
    void kickout(Long userId);

    /**
     * Session 存取演示（PPT：StpUtil.getSession().set / get）
     */
    void putSession(String key, String value);

    Map<String, Object> getSession();
}
