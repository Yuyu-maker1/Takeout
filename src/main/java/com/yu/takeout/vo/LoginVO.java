package com.yu.takeout.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 登录响应（与 PPT 字段保持一致：tokenName / tokenValue / loginId / roles / permissions）
 */
@Data
@Schema(description = "登录响应")
public class LoginVO implements Serializable {

    @Schema(description = "Token 请求头名称")
    private String tokenName;

    @Schema(description = "Token 值")
    private String tokenValue;

    @Schema(description = "登录用户标识")
    private Object loginId;

    @Schema(description = "角色编码列表")
    private List<String> roles;

    @Schema(description = "权限码列表")
    private List<String> permissions;

    // 兼容早期实验册报告里使用的字段
    @Schema(description = "Token 值（兼容字段，同 tokenValue）")
    private String token;

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "用户名")
    private String username;
}
