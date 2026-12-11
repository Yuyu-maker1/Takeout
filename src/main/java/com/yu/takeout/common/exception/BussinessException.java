package com.yu.takeout.common.exception;

import com.yu.takeout.common.enums.CommonResponseEnum;
import lombok.Data;

@Data
public class BussinessException extends RuntimeException {

    //异常信息
    private  CommonResponseEnum responseEnum;

    public BussinessException(CommonResponseEnum responseEnum) {
        super (responseEnum.getMessage());
        this.responseEnum = responseEnum;
    }
}
