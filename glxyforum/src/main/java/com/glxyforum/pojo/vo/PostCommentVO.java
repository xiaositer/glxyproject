package com.glxyforum.pojo.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PostCommentVO {

    /**
     * 评论唯一ID
     */
    private Integer commentId;

    /**
     * 关联帖子ID
     */
    private Integer postId;

    /**
     * 评论者ID
     */
    private Integer userId;

    /**
     * 评论内容
     */
    private String content;

    /**
     * 评论时间
     */
    private LocalDateTime createTime;

    /**
     * 评论状态：1正常 0删除
     */
    private Integer status;

    /**
     * 评论是否为回复评论（不是则为0）
     */
    private Integer parentId;

    /**
     * 被回复的用户ID（用于前端显示“@xxx”），非回复评论则为0
     */
    private Integer replyToUserId;

}
