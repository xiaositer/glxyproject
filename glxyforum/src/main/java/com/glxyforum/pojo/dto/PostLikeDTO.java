package com.glxyforum.pojo.dto;

import lombok.Data;

@Data
public class PostLikeDTO {
    private Integer userId;          // 点赞者ID
    private Integer postId;          // 被点赞帖子ID
}