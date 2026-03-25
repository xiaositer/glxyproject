package com.glxyforum.pojo.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Post {
    private Integer postId;          // 帖子唯一ID
    private Integer userId;          // 发布者ID
    private Integer sectionId;       // 发布板块ID
    private String title;            // 帖子标题
    private String content;          // 帖子内容
    private Integer postStatus;      // 帖子状态：0-草稿，1-公开展示，2-仅自己可见
    private LocalDateTime createTime;         // 创建时间
    private LocalDateTime updateTime;         // 更新时间
    private Integer deleteStatus;    // 删除状态：0-未删除，1-已删除
    private Integer likeCount;      // 点赞数
    private Integer commentCount;    // 评论数
    private Integer collectCount;   // 收藏数
    private String tags;      // 标签ID列表

}
