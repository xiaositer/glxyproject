package com.glxyforum.pojo.dto;

import lombok.Data;

@Data
public class UserLoginDTO {

    /**
     * 校园邮箱/账号
     */
    private String email;

    /**
     * 密码
     */
    private String password;
}
