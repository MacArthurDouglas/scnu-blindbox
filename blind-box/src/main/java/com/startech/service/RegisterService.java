package com.startech.service;

import com.startech.pojo.register.RegisterInfo;

public interface RegisterService {
    String register(RegisterInfo registerInfo) throws RuntimeException;
}
