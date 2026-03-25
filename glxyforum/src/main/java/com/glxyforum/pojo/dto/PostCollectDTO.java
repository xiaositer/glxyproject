package com.glxyforum.pojo.dto;

import lombok.Data;

@Data
public class PostCollectDTO {
    private Integer userId;          // 收藏者ID
    private Integer postId;          // 被收藏帖子ID
    private Integer folderId;        // 所属收藏夹ID
}