package com.yu.takeout.controller;

import cn.dev33.satoken.annotation.SaCheckRole;
import com.yu.takeout.common.ResultVo;
import com.yu.takeout.dto.LoginDTO;
import com.yu.takeout.dto.RegisterDTO;
import com.yu.takeout.service.AuthService;
import com.yu.takeout.vo.LoginVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 认证接口：注册、登录、注销、踢人、Session 演示、角色注解演示
 */
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Tag(name = "认证接口")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    @Operation(summary = "注册账号（密码 BCrypt 加密）")
    public ResultVo<Void> register(@RequestBody @Valid RegisterDTO dto) {
        authService.register(dto);
        return ResultVo.success();
    }

    @PostMapping("/login")
    @Operation(summary = "登录并返回 Token")
    public ResultVo<LoginVO> login(@RequestBody @Valid LoginDTO dto) {
        return ResultVo.success(authService.login(dto));
    }

    @PostMapping("/logout")
    @Operation(summary = "注销当前 Token")
    public ResultVo<Void> logout() {
        authService.logout();
        return ResultVo.success();
    }

    @PostMapping("/kickout/{userId}")
    @Operation(summary = "强制指定用户下线")
    public ResultVo<Void> kickout(@PathVariable Long userId) {
        authService.kickout(userId);
        return ResultVo.success();
    }

    @PostMapping("/session")
    @Operation(summary = "向当前 Session 存入一个值")
    public ResultVo<Void> putSession(@RequestParam String key, @RequestParam String value) {
        authService.putSession(key, value);
        return ResultVo.success();
    }

    @GetMapping("/session")
    @Operation(summary = "读取当前 Session 内容")
    public ResultVo<Map<String, Object>> getSession() {
        return ResultVo.success(authService.getSession());
    }

    @GetMapping("/admin-check")
    @SaCheckRole("ADMIN")
    @Operation(summary = "角色注解演示：仅 ADMIN 角色可访问")
    public ResultVo<String> adminCheck() {
        return ResultVo.success("ADMIN 角色校验通过");
    }
}
