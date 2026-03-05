package com.startech.pojo.login;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginInfo {
    String username;
    String password;
    String checkCode;
    boolean remember;
}
