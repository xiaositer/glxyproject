package com.glxyforum.pojo.vo;

import lombok.Data;

/**
 * 注册响应VO
 */
@Data
public class UserRegisterVO {

    /**
     * 用户唯一ID
     */
    private Integer userId;

    /**
     * 用户名（昵称）
     */
    private String username;

    /**
     * 注册邮箱
     */
    private String email;

    /**
     * 用户头像地址
     */
    private String avatarUrl;

    /**
     * 个人个性签名
     */
    private String signature;

    /**
     * 访问令牌
     */
    private String token;
}
