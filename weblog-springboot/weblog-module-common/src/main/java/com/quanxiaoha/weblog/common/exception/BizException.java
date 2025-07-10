package com.quanxiaoha.weblog.common.exception;

import lombok.Getter;
import lombok.Setter;

/**
 * @author: hyokkto
 * @url: www.quanxiaoha.com
 * @date: 2025-07-07 14:48
 * @description: 业务异常
 **/
@Getter
@Setter
public class BizException extends RuntimeException{
    //异常码
    private String errorCode;
    //错误信息
    private String errorMessage;

    public BizException(BaseExceptionInterface baseExceptionInterface) {
        this.errorCode = baseExceptionInterface.getErrorCode();
        this.errorMessage = baseExceptionInterface.getErrorMessage();
    }
}
