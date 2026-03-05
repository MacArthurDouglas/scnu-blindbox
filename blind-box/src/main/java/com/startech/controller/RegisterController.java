package com.startech.controller;

import com.startech.pojo.Result;
import com.startech.pojo.register.RegisterInfo;
import com.startech.service.RegisterService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
public class RegisterController {
    @Autowired
    RegisterService registerService;

    @PostMapping("/register")
    public Result register(@RequestBody RegisterInfo registerInfo, HttpSession session) throws ServletException, IOException {
        String username = registerInfo.getUsername();
        String password = registerInfo.getPassword();
//        String checkCode=registerInfo.getCheckCode();

/*        if(!checkCode.equalsIgnoreCase(session.getAttribute("checkCode").toString())){
            return new Result(0,"checkCodeError",null);
        }*/
        if(username==null||username.isEmpty()){
            return new Result(0,"用户名为空！",null);
        }
        if(password==null|| password.isEmpty()){
            return new Result(0,"密码为空！",null);
        }
        String errorMsg;
        try {
            errorMsg = registerService.register(registerInfo);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
//        System.out.println(success);
        if(errorMsg!=null) {
            return new Result(0,errorMsg,null);
        }

        return Result.success();
    }
}
