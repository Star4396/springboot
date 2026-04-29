package com.example.springboot.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.springboot.entity.Result;

@RestControllerAdvice   // 所有异常都会在这里捕获
public class GlobalExceptionHandler {

    @ExceptionHandler(CustomException.class)
    public Result handleCustomException(CustomException e) {
        return Result.error(e.getCode(), e.getMsg());
    }

    @ExceptionHandler(Exception.class)
    public Result handleException(Exception e) {
        // 打印异常栈
        e.printStackTrace();
        return Result.error(500, "服务器内部错误"+e.getMessage());
    }
}
