package com.startech.controller;

import com.startech.mapper.UserMapper;
import com.startech.pojo.Result;
import com.startech.pojo.UserAccount;
import com.startech.pojo.UserInfo;
import com.startech.pojo.login.LoginInfo;
import com.startech.service.LoginService;
import com.startech.util.JwtUtils;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@RestController
public class LoginController {
    @Autowired
    LoginService loginService;
    @Autowired
    UserMapper userMapper;
    @PostMapping("/login")
    public Result login(@RequestBody LoginInfo loginInfo, HttpServletResponse response) throws ServletException, IOException {
        String username = loginInfo.getUsername();
        String password = loginInfo.getPassword();
        boolean remember=loginInfo.isRemember();
        System.out.println(remember);
        UserAccount userAccount =loginService.login(username, password);
        if(userAccount ==null) {
            UserInfo userInfo = userMapper.selectUserInfoByStudentId(username);
            if(userInfo==null) {
                return new Result(0,"用户名或密码错误",null);
            }
            username=userInfo.getUsername();
            userAccount =loginService.login(username, password);
            if(userAccount ==null) {
                return new Result(0,"用户名或密码错误",null);
            }
        }
        //登录成功了
        Map<String,Object> claims = new HashMap<>();
        claims.put("id",userAccount.getId());
        claims.put("username",userAccount.getUsername());
        String jwt = JwtUtils.generateJwt(claims);

        if(remember){
            Cookie nameCookie = new Cookie("username", username);
            Cookie passwordCookie = new Cookie("password", password);
            Cookie rememberCookie = new Cookie("remember", "true");
            nameCookie.setMaxAge(60*60*24*7);
            passwordCookie.setMaxAge(60*60*24*7);
            rememberCookie.setMaxAge(60*60*24*7);
            response.addCookie(nameCookie);
            response.addCookie(passwordCookie);
            response.addCookie(rememberCookie);
        }
        return Result.success(jwt);
    }
}
