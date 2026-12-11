package com.yu.takeout.common.enums;

public enum CommonResponseEnum {
    VALID_ERROR(100, "参数校验异常"),
    BAD_USERNAME_OR_PASSWORD(101, "账户不存在或密码错误"),
    CNT_PASSWORD_ERR(102, "密码错误次数过多，账户锁定！"),
    INVALID_TOKEN(105, "无效Token"),
    INVALID_USER(106, "无效用户"),
    UNAUTHORIZED(107, "请先登录"),
    FORBBIDEN_USER(108, "账号已被禁用，请联系管理员"),
    INVALID_PERMISSION(109, "抱歉，您目前无权执行此操作，请联系管理员获取相应权限。"),
    INVALID_ROLE(110, "抱歉，您当前角色无权访问此接口。"),
    NO_FILE(4003, "上传的文件不能为空！"),
    FILE_SIZE_EXCEEDED(4004, "文件大小超过限制（最大10MB）！"),
    FILE_CONTENT_TYPE_INVALID(4005, "文件只支持图片！！！"),
    METHOD_ERROR(4006, "请求方式出错"),
    OBJECT_NOT_EXIST(4007, "信息不存在"),
    REGISTER_USER_EXIST(4008, "注册用户已存在"),
    NULL_POINTER(5001, "空指针异常"),
    UNKNOWN(9999, "未知异常");

    /**
     * 返回码
     */
    private int code;

    /**
     * 返回消息
     */
    private String message;

    CommonResponseEnum(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public String getCodePrefixEnum() {
        return "E";
    }
}
