package com.startech.exception;

import com.startech.pojo.Result;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)//捕获所有异常
    public Result ex(Exception ex) {
//        ex.printStackTrace();
        System.out.println("出现异常了！");

        return Result.error(ex.getMessage());
    }
}
