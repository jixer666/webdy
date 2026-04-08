package com.example.web.annotation;

import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.lang.annotation.*;


@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.METHOD})
@Documented
@ResponseBody
@RestController // 组合
public @interface ResponseResult {
    // 是否忽略
    boolean ignore() default false;
}
