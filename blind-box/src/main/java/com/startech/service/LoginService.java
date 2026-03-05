package com.startech.service;

import com.startech.pojo.UserAccount;

public interface LoginService {
    UserAccount login(String username, String password);
}
