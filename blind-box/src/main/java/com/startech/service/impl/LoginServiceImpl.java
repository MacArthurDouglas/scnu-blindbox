package com.startech.service.impl;

import com.startech.mapper.UserMapper;
import com.startech.pojo.UserAccount;
import com.startech.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoginServiceImpl implements LoginService {
    @Autowired
    UserMapper userMapper;
    public UserAccount login(String username, String password) {

        return userMapper.selectUserAccount(username, password);

    }
}
