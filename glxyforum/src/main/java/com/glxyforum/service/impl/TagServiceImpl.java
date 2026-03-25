package com.glxyforum.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.glxyforum.mapper.TagMapper;
import com.glxyforum.pojo.dto.PostQueryDTO;
import com.glxyforum.pojo.entity.Tag;
import com.glxyforum.pojo.vo.PostVO;
import com.glxyforum.result.PageResult;
import com.glxyforum.service.TagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TagServiceImpl implements TagService {

    @Autowired
    private TagMapper tagMapper;

    @Override
    public List<Tag> getTagList() {

        List<Tag> tagList = tagMapper.getTagList();
        return tagList;

    }

    @Override
    public PageResult getPostsByTag(PostQueryDTO postQueryDTO) {
        PageHelper.startPage(postQueryDTO.getPage(), postQueryDTO.getPageSize());
        Page<PostVO> page = tagMapper.getPostsByTag(postQueryDTO);

        return new PageResult(page.getTotal(), page.getResult());
    }

    @Override
    public List<Tag> getTagSearch(String searchQuery) {

        List<Tag> tagList = tagMapper.getTagSearch(searchQuery);

        return tagList;
    }
}
