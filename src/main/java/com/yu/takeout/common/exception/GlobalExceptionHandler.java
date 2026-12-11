package com.yu.takeout.common.exception;

import cn.dev33.satoken.exception.NotLoginException;
import cn.dev33.satoken.exception.NotPermissionException;
import cn.dev33.satoken.exception.NotRoleException;
import com.yu.takeout.common.ResultVo;
import com.yu.takeout.common.enums.CommonResponseEnum;
//import com.yu.takeout.common.exception.common.BussinessException;
import com.yu.takeout.common.exception.BussinessException;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

import java.io.IOException;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    /**
     * 专门处理文件大小超限异常
     */
    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public ResultVo<String> handleMaxUploadSize(MaxUploadSizeExceededException e, HttpServletResponse response) {
        // 设置 HTTP 状态码为 400
        log.error(e.getMessage(), e);
        response.setStatus(HttpServletResponse.SC_REQUEST_ENTITY_TOO_LARGE);
        // 返回统一的 ResultVo
        return ResultVo.error(CommonResponseEnum.FILE_SIZE_EXCEEDED);
    }

    /**
     * 空指针异常
     */
    @ExceptionHandler(NullPointerException.class)
    public ResultVo<String> handleNullPointer(NullPointerException e, HttpServletResponse response) {
        // 设置 HTTP 状态码为 400
        log.error(e.getMessage(), e);
        response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);

        // 返回统一的 ResultVo
        return ResultVo.error(CommonResponseEnum.NULL_POINTER);
    }


    /**
     * 请求方式出错
     */
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResultVo<String> handleMethodNotSupported(HttpRequestMethodNotSupportedException e, HttpServletResponse response) {
        // 设置 HTTP 状态码为 400
        log.error(e.getMessage(), e);
        response.setStatus(HttpServletResponse.SC_BAD_REQUEST);

        // 返回统一的 ResultVo
        return ResultVo.error(CommonResponseEnum.METHOD_ERROR);
    }

    @ExceptionHandler(BussinessException.class)
    public ResultVo<Object> bussinessExceptionHandle(BussinessException e, HttpServletResponse response) {
        log.error(e.getMessage(), e);
        // 设置 HTTP 状态码为 500
        response.setStatus(HttpServletResponse.SC_BAD_REQUEST);

        // 返回统一的 ResultVo
        return ResultVo.error(e.getResponseEnum());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResultVo<Object> MethodArgumentNotValidExceptionHandler(
            MethodArgumentNotValidException e, HttpServletResponse response) {

        log.error("参数校验失败: {}", e.getMessage(), e);

        // 1. 设置 HTTP 状态码为 400
        response.setStatus(HttpServletResponse.SC_BAD_REQUEST);

        // 2. 提取所有字段错误信息，组装成 Map<字段名, 错误提示>
        Map<String, String> errorMap = e.getBindingResult().getFieldErrors().stream()
                .collect(Collectors.toMap(
                        FieldError::getField,           // key: 字段名
                        FieldError::getDefaultMessage,  // value: 校验注解里的 message
                        (existing, replacement) -> existing + "; " + replacement // 同名多规则合并
                ));

        // 3. 也拼一个纯文本摘要，方便前端快速提示
        String summary = errorMap.entrySet().stream()
                .map(entry -> entry.getKey() + ": " + entry.getValue())
                .collect(Collectors.joining("；"));

        // 4. 返回统一结果（按你 ResultVo 的实际方法调整）
        return ResultVo.error(400, "参数校验失败: " + summary, errorMap);
    }

    @ExceptionHandler(Exception.class)
    public ResultVo<Object> exceptionHandler(Exception e, HttpServletResponse response) {
        log.error(e.getMessage(), e);
        // 设置 HTTP 状态码为 500
        response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);

        // 返回统一的 ResultVo
        return ResultVo.error(CommonResponseEnum.UNKNOWN);
    }

    @ExceptionHandler(NotLoginException.class)
    public ResultVo<Void> handlerNotLoginException(NotLoginException e, HttpServletResponse response) {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        String message;
        if (e.getType().equals(NotLoginException.NOT_TOKEN)) {
            message = "未能读取到有效 token";
        } else if (e.getType().equals(NotLoginException.INVALID_TOKEN) || e.getType().equals(NotLoginException.TOKEN_FREEZE)) {
            message = "您的登录信息已过期，请重新登录以继续访问。";
            // [ do something ...] websocket close
            // sendWsClose();
        } else if (e.getType().equals(NotLoginException.TOKEN_TIMEOUT)) {
            message = "token 已过期";
        } else if (e.getType().equals(NotLoginException.BE_REPLACED)) {
            message = "token 已被顶下线";
        } else if (e.getType().equals(NotLoginException.KICK_OUT)) {
            message = "token 已被踢下线";
        } else if (e.getType().equals(NotLoginException.NO_PREFIX)) {
            message = "未按照指定前缀提交 token";
        } else {
            message = "当前会话未登录";
        }
        return new ResultVo<>(CommonResponseEnum.INVALID_TOKEN.getCode(), message);
    }

    @ExceptionHandler(NotPermissionException.class)
    public ResultVo<Void> handlerNotPermissionException(NotPermissionException e, HttpServletResponse response) {
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        return ResultVo.error(CommonResponseEnum.INVALID_PERMISSION);
    }

    @ExceptionHandler(NotRoleException.class)
    public ResultVo<Void> handlerNoRoleException(NotRoleException e, HttpServletResponse response) {
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        return ResultVo.error(CommonResponseEnum.INVALID_ROLE);
    }


}
