package com.xinxuan.retail.common.exception;

import com.xinxuan.retail.common.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * ClassName: GlobalExceptionHandler Package: com.xinxuan.retail.common.exception
 * Createtime:2026-03-30
 */
@Slf4j //自动生成log变量用于日志记录 方便记录异常信息
@RestControllerAdvice //用于捕获所有控制器的异常
public class GlobalExceptionHandler {


    // 1. 业务异常（自定义）
    @ExceptionHandler(BusinessException.class)
    public Result<?> handleBusinessException(BusinessException e) {
        return Result.error(e.getCode(), e.getMessage());
    }


    //处理运行时异常
    @ExceptionHandler(RuntimeException.class)
    public Result<?> handleRuntimeException(RuntimeException e){
        log.error("运行时异常:",e);
        return Result.error(e.getMessage());
    }


    //处理所有异常
    @ExceptionHandler(Exception.class)
    public Result<?> handleException(Exception e ){
        log.error("系统异常",e);
        return Result.error("系统内部错误");

    }


}
