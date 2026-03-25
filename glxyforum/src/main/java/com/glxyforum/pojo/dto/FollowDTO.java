package com.glxyforum.pojo.dto;

import lombok.Data;

@Data
public class FollowDTO {
    private Integer userId;         // 当前用户ID
    private Integer followUserId;   // 被关注用户ID
}