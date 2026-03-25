package com.glxyforum.pojo.dto;

import com.glxyforum.pojo.entity.Post;
import lombok.Data;

@Data
public class ReadPostVO {

    private Post post;

    private String userName;

    private String avatar_url;

}
