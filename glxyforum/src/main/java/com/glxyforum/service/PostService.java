package com.glxyforum.service;

import com.glxyforum.pojo.dto.PostAddDTO;
import com.glxyforum.pojo.dto.PostQueryDTO;
import com.glxyforum.pojo.dto.ReadPostVO;
import com.glxyforum.pojo.dto.CommentAddDTO;
import com.glxyforum.pojo.dto.PostLikeDTO;
import com.glxyforum.pojo.dto.PostCollectDTO;
import com.glxyforum.pojo.dto.PostUpdateDTO;
import com.glxyforum.pojo.dto.PostEditVO;
import com.glxyforum.pojo.vo.PostCommentVO;
import com.glxyforum.result.PageResult;

import java.util.List;

public interface PostService {


    /**
     * 获取帖子列表
     * @param postQueryDTO
     * @return
     */
    PageResult getPosts(PostQueryDTO postQueryDTO);

    /**
     * 添加帖子
     * @param postAddDTO
     */
    void addPost(PostAddDTO postAddDTO);

    /**
     * 根据帖子ID查询帖子
     * @param postId
     * @return
     */
    ReadPostVO readPost(Integer postId);

    /**
     * 获取帖子评论列表
     * @param postId
     * @return
     */
    List<PostCommentVO> getCommentList(Integer postId);

    /**
     * 添加帖子评论
     * @param commentAddDTO
     */
    void addComment(CommentAddDTO commentAddDTO);

    /**
     * 根据热度获取帖子列表（点赞+收藏+评论总和排序）
     * @param postQueryDTO
     * @return
     */
    PageResult getHotPosts(PostQueryDTO postQueryDTO);

    /**
     * 用户点赞/取消点赞帖子
     * @param postLikeDTO
     */
    void likePost(PostLikeDTO postLikeDTO);

    /**
     * 检查用户对帖子的点赞状态
     * @param userId
     * @param postId
     * @return
     */
    boolean checkLikeStatus(Integer userId, Integer postId);

    /**
     * 用户收藏/取消收藏帖子
     * @param postCollectDTO
     */
    void collectPost(PostCollectDTO postCollectDTO);

    /**
     * 检查用户对帖子的收藏状态
     * @param userId
     * @param postId
     * @return
     */
    boolean checkCollectStatus(Integer userId, Integer postId);

    /**
     * 修改帖子
     * @param postUpdateDTO
     */
    void updatePost(PostUpdateDTO postUpdateDTO);

    /**
     * 获取帖子详情用于编辑
     * @param postId
     * @return
     */
    PostEditVO getPostForEdit(Integer postId);

    /**
     * 软删除帖子（将帖子移到回收站）
     * @param postId
     * @param userId
     */
    void deletePost(Integer postId, Integer userId);

    /**
     * 彻底删除帖子（从数据库中删除）
     * @param postId
     * @param userId
     */
    void permanentlyDeletePost(Integer postId, Integer userId);

    /**
     * 还原已删除的帖子到草稿箱
     * @param postId
     * @param userId
     */
    void restorePost(Integer postId, Integer userId);
}