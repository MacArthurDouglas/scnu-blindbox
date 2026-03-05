package com.startech.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserInfo {
    Integer id;
    String username;
    String mail ;
    String college;
    String major;
    String studentId;
}
