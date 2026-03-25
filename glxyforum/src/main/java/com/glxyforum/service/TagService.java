package com.glxyforum.service;

import com.glxyforum.pojo.dto.PostQueryDTO;
import com.glxyforum.pojo.entity.Tag;
import com.glxyforum.result.PageResult;

import java.util.List;

public interface TagService {



    /**
     * 获取标签列表
     * @return
     */
    List<Tag> getTagList();

    /**
     * 根据标签获取帖子列表
     * @param postQueryDTO
     * @return
     */
    PageResult getPostsByTag(PostQueryDTO postQueryDTO);

    /**
     * 搜索标签
     * @param searchQuery
     * @return
     */
    List<Tag> getTagSearch(String searchQuery);
}
