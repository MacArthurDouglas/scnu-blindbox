package com.startech.service.impl;

import com.startech.mapper.UserMapper;
import com.startech.pojo.UserAccount;
import com.startech.pojo.UserInfo;
import com.startech.pojo.register.RegisterInfo;
import com.startech.service.RegisterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class RegisterServiceImpl implements RegisterService {

    @Autowired
    UserMapper userMapper;

    //返回错误信息
    public String register(RegisterInfo registerInfo) throws RuntimeException {
        String username = registerInfo.getUsername();
        String password = registerInfo.getPassword();
        String mail = registerInfo.getMail();
        String college = registerInfo.getCollege();
        String major = registerInfo.getMajor();
        String studentID = registerInfo.getStudentID();

        UserAccount u = userMapper.selectUserAccountByUsername(username);
        if (u != null) {
//            return false;
            return "用户名已存在！";
        }
        UserInfo uInfo = userMapper.selectUserInfoByStudentId(studentID);
        if (uInfo != null) {
//            throw new RuntimeException("学号已存在！");
            return "学号已存在！";
        }
        UserInfo userInfo = new UserInfo();
        userInfo.setUsername(username);
        userInfo.setMail(mail);
        userInfo.setCollege(college);
        userInfo.setMajor(major);
        userInfo.setStudentId(studentID);
        Integer i1 = userMapper.addUserInfo(userInfo);
        if (i1==0){
            throw new RuntimeException("调用userMapper.addUserInfo(userInfo)方法失败！");
        }
        Integer user_info_id=userInfo.getId();
        UserAccount userAccount = new UserAccount();
        userAccount.setUsername(username);
        userAccount.setPassword(password);
        userAccount.setUserAccountId(user_info_id);
        Integer i = userMapper.addUser(userAccount);
        if (i==0){
            throw new RuntimeException("调用userMapper.addUser(userAccount)方法失败！");
        }
        return null;

    }
}
