package com.glxyforum.pojo.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class PostAddDTO {
    private Integer userId;          // 发布者ID
    private Integer sectionId;       // 发布板块ID
    private String title;            // 帖子标题
    private String content;          // 帖子内容
    private Integer postStatus;      // 帖子状态：0-草稿，1-公开展示，2-仅自己可见
    private String tags;   // 标签列表
    private String tagIds; // 标签ID列表
}
