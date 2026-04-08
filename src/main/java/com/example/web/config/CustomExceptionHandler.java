package com.example.web.config;

import com.example.web.vo.model.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.BindException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class CustomExceptionHandler {

    // 参数校验的异常处理
    @ExceptionHandler(BindException.class)
    public Result validatedBindException(BindException e) {
        String message = e.getAllErrors().get(0).getDefaultMessage();
        log.error("异常:",e);
        return Result.fail("参数异常，请联系管理员");
    }

    // 控制器层的全局异常处理
    // ExceptionHandler 注解的作用是：要处理哪种类信息的异常
    @ExceptionHandler(Exception.class)
    public Result handlerException(Exception e) {
        log.error("异常:",e);
        return Result.fail("出现异常，请联系管理员");
    }
}
