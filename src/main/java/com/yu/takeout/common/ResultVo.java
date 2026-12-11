package com.yu.takeout.common;

import com.yu.takeout.common.enums.CommonResponseEnum;
import lombok.Data;


@Data
public class ResultVo<T> {

    /**
     * 编码：0成功，其它数字为失败
     */
    private Integer code = 0;

    /**
     * 返回信息
     */
    private String message = "SUCCESS";

    /**
     * 响应数据
     */
    private T data;

    public ResultVo() {
    }

    public ResultVo(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

    public ResultVo(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public static <T> ResultVo<T> success() {
        ResultVo<T> result = new ResultVo<>();
        result.data = null;
        return result;
    }

    public static <T> ResultVo<T> success(T data) {
        ResultVo<T> result = new ResultVo<>();
        result.data = data;
        return result;
    }

    public static <T> ResultVo<T> error(Integer code, String message, T data) {
        return new ResultVo<>(code, message, data);
    }

    public static <T> ResultVo<T> error(CommonResponseEnum responseEnum) {
        ResultVo<T> result = new ResultVo<>();
        result.code = responseEnum.getCode();  //getResponseCode(responseEnum);
        result.message = responseEnum.getMessage();
        result.data = null;
        return result;
    }

}
