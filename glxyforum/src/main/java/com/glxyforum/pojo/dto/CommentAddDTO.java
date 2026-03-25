package com.glxyforum.pojo.dto;

import lombok.Data;

@Data
public class CommentAddDTO {
    private Integer postId;          // 关联帖子ID
    private Integer userId;          // 评论者ID
    private String content;          // 评论内容
    private Integer parentId;        // 评论是否为回复评论（不是则为0）
    private Integer replyToUserId;   // 被回复的用户ID（用于前端显示"@xxx"），非回复评论则为0
}