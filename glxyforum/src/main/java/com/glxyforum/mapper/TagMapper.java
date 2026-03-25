package com.glxyforum.mapper;

import com.github.pagehelper.Page;
import com.glxyforum.pojo.dto.PostQueryDTO;
import com.glxyforum.pojo.entity.Tag;
import com.glxyforum.pojo.vo.PostVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface TagMapper {
    /**
     * 获取标签列表
     * @return
     */
    @Select("select tag_name, tag_id from post_tag")
    List<Tag> getTagList();

    /**
     * 根据标签ID获取帖子列表
     * @param postQueryDTO
     * @return
     */
    Page<PostVO> getPostsByTag(PostQueryDTO postQueryDTO);

    /**
     * 标签搜索
     * @param searchQuery
     * @return
     */
    @Select("select tag_name, tag_id from post_tag where tag_name like concat('%',#{searchQuery},'%')")
    List<Tag> getTagSearch(String searchQuery);
}
