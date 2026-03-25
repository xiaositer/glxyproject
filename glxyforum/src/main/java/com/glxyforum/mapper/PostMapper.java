package com.glxyforum.mapper;


import com.github.pagehelper.Page;
import com.glxyforum.pojo.dto.PostQueryDTO;
import com.glxyforum.pojo.entity.Post;
import com.glxyforum.pojo.entity.PostTagRelation;
import com.glxyforum.pojo.entity.Comment;
import com.glxyforum.pojo.vo.PostCommentVO;
import com.glxyforum.pojo.vo.PostVO;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface PostMapper {

    /**
     * 获取帖子列表
     * @param postQueryDTO
     * @return
     */
    Page<PostVO> getPosts(PostQueryDTO postQueryDTO);

    /**
     * 添加帖子
     * @param post
     */
    void addPost(Post post);

    /**
     * 批量插入标签关联表
     * @param relationList
     */
    void batchInsertPostTagRelation(@Param("relationList") List<PostTagRelation> relationList);

    /**
     * 根据帖子ID查询帖子
     * @param postId
     * @return
     */
    @Select("select * from post where post_id = #{postId}")
    Post SelectPostById(Integer postId);

    /**
     * 根据用户ID查询用户名
     * @param userId
     * @return
     */
    @Select("select username from user where user_id = #{userId}")
    String SelectUserNameById(Integer userId);

    /**
     * 根据用户ID查询用户头像
     * @param userId
     * @return
     */
    @Select("select avatar_url from user where user_id = #{userId}")
    String SelectAvatarUrlById(Integer userId);

    /**
     * 根据帖子ID查询帖子评论列表
     * @param postId
     * @return
     */
    @Select("select * from comment where post_id = #{postId} and status = 1")
    List<PostCommentVO> getCommentList(Integer postId);

    /**
     * 添加评论
     * @param comment
     */
    void addComment(Comment comment);

    /**
     * 更新帖子评论数
     * @param postId
     */
    void updateCommentCount(Integer postId);

    /**
     * 根据热度获取帖子列表（点赞+收藏+评论总和排序）
     * @param postQueryDTO
     * @return
     */
    Page<PostVO> getHotPosts(PostQueryDTO postQueryDTO);

    /**
     * 检查用户是否已点赞该帖子
     * @param userId
     * @param postId
     * @return
     */
    Integer checkUserLike(@Param("userId") Integer userId, @Param("postId") Integer postId);

    /**
     * 添加点赞记录
     * @param userId
     * @param postId
     */
    void addLikeRecord(@Param("userId") Integer userId, @Param("postId") Integer postId);

    /**
     * 删除点赞记录
     * @param userId
     * @param postId
     */
    void deleteLikeRecord(@Param("userId") Integer userId, @Param("postId") Integer postId);

    /**
     * 更新帖子点赞数（增加）
     * @param postId
     */
    void updateLikeCountIncrement(Integer postId);

    /**
     * 更新帖子点赞数（减少）
     * @param postId
     */
    void updateLikeCountDecrement(Integer postId);

    /**
     * 检查用户是否已收藏该帖子
     * @param userId
     * @param postId
     * @return
     */
    Integer checkUserCollect(@Param("userId") Integer userId, @Param("postId") Integer postId);

    /**
     * 添加收藏记录
     * @param userId
     * @param postId
     * @param folderId
     */
    void addCollectRecord(@Param("userId") Integer userId, @Param("postId") Integer postId, @Param("folderId") Integer folderId);

    /**
     * 删除收藏记录
     * @param userId
     * @param postId
     */
    void deleteCollectRecord(@Param("userId") Integer userId, @Param("postId") Integer postId);

    /**
     * 更新帖子收藏数（增加）
     * @param postId
     */
    void updateCollectCountIncrement(Integer postId);

    /**
     * 更新帖子收藏数（减少）
     * @param postId
     */
    void updateCollectCountDecrement(Integer postId);

    /**
     * 修改帖子
     * @param post
     */
    void updatePost(Post post);

    /**
     * 删除帖子的标签关联
     * @param postId
     */
    void deletePostTagRelation(Integer postId);

    /**
     * 获取帖子的标签ID列表
     * @param postId
     * @return
     */
    @Select("select tag_id from post_tag_relation where post_id = #{postId}")
    List<Integer> getPostTagIds(Integer postId);

    /**
     * 软删除帖子（将delete_status设置为1）
     * @param postId
     */
    @Update("UPDATE post SET delete_status = 1 WHERE post_id = #{postId}")
    void softDeletePost(Integer postId);

    /**
     * 硬删除帖子（从数据库中删除）
     * @param postId
     */
    @Delete("DELETE FROM post WHERE post_id = #{postId}")
    void hardDeletePost(Integer postId);

    /**
     * 还原已删除的帖子到草稿箱
     * @param postId
     */
    @Update("UPDATE post SET delete_status = 0, post_status = 0 WHERE post_id = #{postId}")
    void restorePost(Integer postId);

    @Delete("DELETE FROM comment WHERE post_id = #{postId}")
    void deleteCommentsByPostId(Integer postId);

    @Delete("DELETE FROM post_like WHERE post_id = #{postId}")
    void deleteLikesByPostId(Integer postId);

    @Delete("DELETE FROM collection WHERE post_id = #{postId}")
    void deleteCollectionsByPostId(Integer postId);
}