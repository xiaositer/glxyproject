package com.glxyforum.pojo.entity;


import lombok.Data;
import java.time.LocalDateTime;

/**
 * 用户实体类，对应数据库user表
 */
@Data
public class User {

    /**
     * 用户唯一ID，主键，自增
     */
    private Integer userId;

    /**
     * 用户名（昵称）
     */
    private String username;

    /**
     * 加密密码
     */
    private String password;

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
     * 用户注册时间
     */
    private LocalDateTime createTime;

    /**
     * 信息更新时间
     */
    private LocalDateTime updateTime;

    /**
     * 账号状态：1-正常，0-禁用
     */
    private Integer status;
}

