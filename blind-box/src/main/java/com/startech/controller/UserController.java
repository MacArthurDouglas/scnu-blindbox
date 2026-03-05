package com.startech.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.startech.pojo.Result;
import com.startech.pojo.UserAccount;
import com.startech.pojo.UserInfo;
import com.startech.pojo.login.LoginInfo;
import com.startech.pojo.register.RegisterInfo;
import com.startech.service.UserService;
import com.startech.util.JwtUtils;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@RestController
public class UserController {
    @Autowired
    private UserService userService;


    @GetMapping("/getUserInfo")
    public Result getUserInfo(HttpSession session) {
        UserInfo userInfo = userService.getUserInfo(session);
        return Result.success(userInfo);
    }



}
