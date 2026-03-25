package com.glxyforum.pojo.entity;

import lombok.Data;

@Data
public class PostTagRelation {

    private Integer postId;     // 帖子ID
    private Integer tagId;      // 标签ID

}
