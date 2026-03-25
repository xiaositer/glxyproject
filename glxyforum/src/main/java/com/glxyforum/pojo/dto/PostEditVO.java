package com.glxyforum.pojo.dto;

import com.glxyforum.pojo.entity.Post;
import lombok.Data;

import java.util.List;

@Data
public class PostEditVO {
    private Post post;
    private List<Integer> tagIds;
}