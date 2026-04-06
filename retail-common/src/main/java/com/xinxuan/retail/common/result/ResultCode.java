package com.xinxuan.retail.common.result;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * ClassName: ResultCode Package: com.xinxuan.retail.common.result
 * Createtime:2026-03-30
 */
@Getter
@AllArgsConstructor
public enum ResultCode {

    SUCCESS(200,"操作成功"),
    ERROR(500,"系统错误"),

    //客户端错误 4XX
    PARAM_ERROR(400,"参数错误"),
    UNAUTHORIZED(401,"未授权"),
    FORBIDDEN(403,"禁止访问");

    private final Integer code;
    private final String message;
}
