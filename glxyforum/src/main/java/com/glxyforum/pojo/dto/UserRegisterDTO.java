package com.glxyforum.pojo.dto;

import lombok.Data;

/**
 * 用户注册请求DTO
 */
@Data
public class UserRegisterDTO {

    /**
     * 用户名（昵称）
     */
    private String username;

    /**
     * 密码
     */
    private String password;

    /**
     * 注册邮箱（校园邮箱）
     */
    private String email;
}
