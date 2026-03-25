package com.glxyforum.pojo.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserFollowVO {
    /**
     * 被关注用户ID
     */
    private Integer userId;

    /**
     * 用户名
     */
    private String username;

    /**
     * 用户头像地址
     */
    private String avatarUrl;

    /**
     * 个人个性签名
     */
    private String signature;

    /**
     * 账号状态
     */
    private Integer status;

    /**
     * 关注时间（当前用户关注该用户的时间）
     */
    private LocalDateTime followTime;
}