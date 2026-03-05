package com.startech.service;

import com.startech.pojo.UserAccount;
import com.startech.pojo.UserInfo;
import com.startech.pojo.register.RegisterInfo;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

public interface UserService {

    UserInfo getUserInfo(HttpSession session);
}
