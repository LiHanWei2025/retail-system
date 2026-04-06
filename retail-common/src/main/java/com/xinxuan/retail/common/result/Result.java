package com.xinxuan.retail.common.result;

import lombok.Data;

/**
 * ClassName: Result Package: com.xinxuan.retail.common
 * Createtime:2026-03-30
 */
@Data
public class Result<T> {

    //状态码，消息，数据
    private Integer code;
    private String message;
    private T data;

    private Result(){};

    private Result(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    //==========成功返回的方法==========
    public static <T> Result<T> success(){
        return new Result<>(ResultCode.SUCCESS.getCode(),ResultCode.SUCCESS.getMessage(),null);
    }

    //返回数据
    public static<T> Result<T> success(T data){
        return new Result<>(ResultCode.SUCCESS.getCode(),ResultCode.SUCCESS.getMessage(),data);
    }

    //返回数据+自定义消息
    public static<T> Result<T> success(String message,T data){
        return new Result<>(ResultCode.SUCCESS.getCode(),message,data);
    }


    //==========返回失败的方法==========
    public static <T> Result<T> error(){
        return new Result<>(ResultCode.ERROR.getCode(),ResultCode.ERROR.getMessage(),null);
    }


    public static <T> Result<T> error(T data){
        return new Result<>(ResultCode.ERROR.getCode(),ResultCode.ERROR.getMessage(),data);
    }

    public static <T> Result<T> error(String message) {
        return new Result<>(ResultCode.ERROR.getCode(), message, null);
    }

    public static <T> Result<T> error(String message,T data){
        return new Result<>(ResultCode.ERROR.getCode(),message,data);
    }

    public static <T> Result<T> error(Integer code, String message) {
        return new Result<>(code, message, null);
    }


}
