package com.startech.service.impl;

import com.startech.mapper.UserMapper;
import com.startech.pojo.UserAccount;
import com.startech.pojo.UserInfo;
import com.startech.pojo.register.RegisterInfo;
import com.startech.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    UserMapper userMapper;




    @Override
    public UserInfo getUserInfo(HttpSession session) {
        String username = (String) session.getAttribute("username");
        UserInfo userInfo = new UserInfo();
        userInfo.setUsername(username);
        return userInfo;
    }



}
