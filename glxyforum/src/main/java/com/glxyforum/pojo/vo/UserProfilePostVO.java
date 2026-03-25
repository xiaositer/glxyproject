package com.glxyforum.pojo.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserProfilePostVO {

    private Integer postId;          // 帖子ID
    private String title;            // 帖子标题
    private String content;           // 帖子内容
    private Integer likeCount;       // 点赞数
    private Integer commentCount;    // 评论数
    private Integer collectCount;    // 收藏数
    private String tags;    // 标签列表
    private LocalDateTime createTime;         // 创建时间

}
