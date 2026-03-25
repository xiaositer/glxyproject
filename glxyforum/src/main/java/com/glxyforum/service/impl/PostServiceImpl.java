package com.glxyforum.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.glxyforum.mapper.PostMapper;
import com.glxyforum.pojo.dto.PostAddDTO;
import com.glxyforum.pojo.dto.PostQueryDTO;
import com.glxyforum.pojo.dto.ReadPostVO;
import com.glxyforum.pojo.dto.CommentAddDTO;
import com.glxyforum.pojo.dto.PostLikeDTO;
import com.glxyforum.pojo.dto.PostCollectDTO;
import com.glxyforum.pojo.dto.PostUpdateDTO;
import com.glxyforum.pojo.dto.PostEditVO;
import com.glxyforum.pojo.entity.Post;
import com.glxyforum.pojo.entity.PostTagRelation;
import com.glxyforum.pojo.entity.Comment;
import com.glxyforum.pojo.vo.PostCommentVO;
import com.glxyforum.pojo.vo.PostVO;
import com.glxyforum.result.PageResult;
import com.glxyforum.service.PostService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class PostServiceImpl implements PostService {


    @Autowired
    private PostMapper postMapper;

    @Override
    public PageResult getPosts(PostQueryDTO postQueryDTO) {

        PageHelper.startPage(postQueryDTO.getPage(), postQueryDTO.getPageSize());
        Page<PostVO> page = postMapper.getPosts(postQueryDTO);

        return new PageResult(page.getTotal(), page.getResult());
    }

    @Override
    public void addPost(PostAddDTO postAddDTO) {

        Post post = new Post();

        BeanUtils.copyProperties(postAddDTO, post);
        post.setDeleteStatus(0);
        post.setCreateTime(LocalDateTime.now()); // 创建时间：当前时间
        post.setUpdateTime(LocalDateTime.now()); // 更新时间：初始与创建时间一致

        postMapper.addPost(post);

        List<Integer> tagIdList = parseTagIds(postAddDTO.getTagIds());
        List<PostTagRelation> relationList = new ArrayList<>();
        for (Integer tagId : tagIdList) {
            PostTagRelation relation = new PostTagRelation();
            relation.setPostId(post.getPostId());
            relation.setTagId(tagId);
            relationList.add(relation);
        }

        // 6. 批量插入标签关联表
        if (!relationList.isEmpty()) {
            postMapper.batchInsertPostTagRelation(relationList);
        }
    }

    @Override
    public ReadPostVO readPost(Integer postId) {

        ReadPostVO readPostVO = new ReadPostVO();

        Post post = postMapper.SelectPostById(postId);
        readPostVO.setPost(post);
        readPostVO.setUserName(postMapper.SelectUserNameById(post.getUserId()));
        readPostVO.setAvatar_url(postMapper.SelectAvatarUrlById(post.getUserId()));

        return readPostVO;
    }

    @Override
    public List<PostCommentVO> getCommentList(Integer postId) {

        List<PostCommentVO> postCommentVO = postMapper.getCommentList(postId);

        return postCommentVO;
    }

    @Override
    public void addComment(CommentAddDTO commentAddDTO) {
        Comment comment = new Comment();
        BeanUtils.copyProperties(commentAddDTO, comment);
        comment.setStatus((byte) 1);
        comment.setCreateTime(LocalDateTime.now());
        postMapper.addComment(comment);
        // 更新帖子评论数
        postMapper.updateCommentCount(commentAddDTO.getPostId());
    }

    @Override
    public PageResult getHotPosts(PostQueryDTO postQueryDTO) {
        PageHelper.startPage(postQueryDTO.getPage(), postQueryDTO.getPageSize());
        Page<PostVO> page = postMapper.getHotPosts(postQueryDTO);
        return new PageResult(page.getTotal(), page.getResult());
    }

    @Override
    public void likePost(PostLikeDTO postLikeDTO) {
        Integer count = postMapper.checkUserLike(postLikeDTO.getUserId(), postLikeDTO.getPostId());
        if (count > 0) {
            // 已点赞，取消点赞
            postMapper.deleteLikeRecord(postLikeDTO.getUserId(), postLikeDTO.getPostId());
            postMapper.updateLikeCountDecrement(postLikeDTO.getPostId());
        } else {
            // 未点赞，添加点赞
            postMapper.addLikeRecord(postLikeDTO.getUserId(), postLikeDTO.getPostId());
            postMapper.updateLikeCountIncrement(postLikeDTO.getPostId());
        }
    }

    @Override
    public boolean checkLikeStatus(Integer userId, Integer postId) {
        Integer count = postMapper.checkUserLike(userId, postId);
        return count > 0;
    }

    @Override
    public void collectPost(PostCollectDTO postCollectDTO) {
        Integer count = postMapper.checkUserCollect(postCollectDTO.getUserId(), postCollectDTO.getPostId());
        if (count > 0) {
            // 已收藏，取消收藏
            postMapper.deleteCollectRecord(postCollectDTO.getUserId(), postCollectDTO.getPostId());
            postMapper.updateCollectCountDecrement(postCollectDTO.getPostId());
        } else {
            // 未收藏，添加收藏
            postMapper.addCollectRecord(postCollectDTO.getUserId(), postCollectDTO.getPostId(), postCollectDTO.getFolderId());
            postMapper.updateCollectCountIncrement(postCollectDTO.getPostId());
        }
    }

    @Override
    public boolean checkCollectStatus(Integer userId, Integer postId) {
        Integer count = postMapper.checkUserCollect(userId, postId);
        return count > 0;
    }

    @Override
    public void updatePost(PostUpdateDTO postUpdateDTO) {
        Post post = new Post();
        BeanUtils.copyProperties(postUpdateDTO, post);
        post.setUpdateTime(LocalDateTime.now());
        postMapper.updatePost(post);
        
        // 删除原有的标签关联
        postMapper.deletePostTagRelation(postUpdateDTO.getPostId());
        
        // 添加新的标签关联
        List<Integer> tagIdList = parseTagIds(postUpdateDTO.getTagIds());
        List<PostTagRelation> relationList = new ArrayList<>();
        for (Integer tagId : tagIdList) {
            PostTagRelation relation = new PostTagRelation();
            relation.setPostId(postUpdateDTO.getPostId());
            relation.setTagId(tagId);
            relationList.add(relation);
        }
        
        // 批量插入标签关联表
        if (!relationList.isEmpty()) {
            postMapper.batchInsertPostTagRelation(relationList);
        }
    }

    @Override
    public PostEditVO getPostForEdit(Integer postId) {
        PostEditVO postEditVO = new PostEditVO();
        
        // 获取帖子信息
        Post post = postMapper.SelectPostById(postId);
        postEditVO.setPost(post);
        
        // 获取帖子标签ID列表
        List<Integer> tagIds = postMapper.getPostTagIds(postId);
        postEditVO.setTagIds(tagIds);
        
        return postEditVO;
    }

    @Override
    public void deletePost(Integer postId, Integer userId) {
        Post post = postMapper.SelectPostById(postId);
        if (post == null) {
            throw new RuntimeException("帖子不存在");
        }
        if (!post.getUserId().equals(userId)) {
            throw new RuntimeException("无权限删除该帖子");
        }
        postMapper.softDeletePost(postId);
    }

    @Override
    public void permanentlyDeletePost(Integer postId, Integer userId) {
        Post post = postMapper.SelectPostById(postId);
        if (post == null) {
            throw new RuntimeException("帖子不存在");
        }
        if (!post.getUserId().equals(userId)) {
            throw new RuntimeException("无权限删除该帖子");
        }
        postMapper.deletePostTagRelation(postId);
        postMapper.deleteCommentsByPostId(postId);
        postMapper.deleteLikesByPostId(postId);
        postMapper.deleteCollectionsByPostId(postId);
        postMapper.hardDeletePost(postId);
    }

    @Override
    public void restorePost(Integer postId, Integer userId) {
        Post post = postMapper.SelectPostById(postId);
        if (post == null) {
            throw new RuntimeException("帖子不存在");
        }
        if (!post.getUserId().equals(userId)) {
            throw new RuntimeException("无权限操作该帖子");
        }
        postMapper.restorePost(postId);
    }

    private List<Integer> parseTagIds(String tagIdsStr) {
        List<Integer> tagIdList = new ArrayList<>();

        // 空值校验（仅保留基础空值判断）
        if (!StringUtils.hasText(tagIdsStr)) {
            return tagIdList;
        }

        // 步骤1：拆分字符串
        String[] tagIdArray = tagIdsStr.split("#");

        // 步骤2：遍历数组，仅过滤空值+转换类型（无异常捕获、无去重）
        for (String tagIdStr : tagIdArray) {
            if (StringUtils.hasText(tagIdStr)) {
                // 直接转换，不做异常处理
                Integer tagId = Integer.parseInt(tagIdStr);
                tagIdList.add(tagId); // 直接添加，不去重
            }
        }

        return tagIdList;
    }
}