package com.xinxuan.retail.common.exception;

import com.xinxuan.retail.common.result.ResultCode;
import lombok.Data;

@Data
public class BusinessException extends RuntimeException {
    private Integer code;
    private String message;

    public BusinessException(ResultCode resultCode) {
        this.code = resultCode.getCode();
        this.message = resultCode.getMessage();
    }

    public BusinessException(Integer code, String message) {
        this.code = code;
        this.message = message;
    }
}