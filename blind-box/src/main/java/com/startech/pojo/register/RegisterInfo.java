package com.startech.pojo.register;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterInfo {

    private String username;
    private String password;
    private String studentID;
    private String major;
    private String mail;
    private String college;
    private String checkCode;


}
