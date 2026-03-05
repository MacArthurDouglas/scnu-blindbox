package com.startech.mapper;

import com.startech.pojo.UserAccount;
import com.startech.pojo.UserInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserMapper {
    UserAccount selectUserAccountByUsername(@Param("username")String username);
    Integer addUser(UserAccount userAccount);
    UserAccount selectUserAccount(@Param("username")String username, @Param("password") String password);

    Integer addUserInfo(UserInfo userInfo);
    UserInfo selectUserInfoByUsername(@Param("username")String username);
    UserInfo selectUserInfoByUserId(@Param("userId")String userId);

    UserInfo selectUserInfoByStudentId(String studentId);
//    Integer updateUserAccount(@Param("username")String username, @Param("password")String password,@Param("user_info_id")Integer user_info_id);
}
