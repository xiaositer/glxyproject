package com.glxyforum.pojo.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PostVO {
    private Integer postId;          // 帖子ID
    private String title;            // 帖子标题
    private String content;           // 帖子内容
    private Integer userId;          // 发布者ID
    private String username;         // 发布者用户名
    private String avatarUrl;        // 发布者头像
    private Integer likeCount;       // 点赞数
    private Integer commentCount;    // 评论数
    private Integer collectCount;    // 收藏数
    private String tags;    // 标签列表
    private LocalDateTime createTime;         // 创建时间
}
