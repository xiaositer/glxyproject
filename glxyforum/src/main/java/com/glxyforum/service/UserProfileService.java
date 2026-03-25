package com.glxyforum.service;

import com.glxyforum.pojo.dto.*;
import com.glxyforum.pojo.vo.*;

import java.util.List;

public interface UserProfileService {

    /**
     * 获取用户信息
     * @param userId
     * @return
     */
    UserGetProfileVO getUserProfile(Integer userId);

    /**
     * 获取用户帖子列表
     * @param userId
     * @return
     */
    List<UserProfilePostVO> getUserPostList(Integer userId);

    /**
     * 获取用户已发布的帖子
     * @param userId
     * @return
     */
    List<UserProfilePostVO> getPublishedPosts(Integer userId);

    /**
     * 获取用户已删除的帖子
     * @param userId
     * @return
     */
    List<UserProfilePostVO> getDeletedPosts(Integer userId);

    /**
     * 获取用户草稿箱的帖子
     * @param userId
     * @return
     */
    List<UserProfilePostVO> getDraftPosts(Integer userId);

    /**
     * 获取用户收藏夹列表
     * @param userId
     * @return
     */
    List<FolderListVO> getUserFolderList(Integer userId);

    /**
     * 获取用户收藏夹列表
     * @param userId
     * @return
     */
    List<CollectFolderListVO> getCollectFolderList(Integer userId);

    /**
     * 添加收藏夹
     * @param addFolderDTO
     */
    void addFolder(AddFolderDTO addFolderDTO);

    /**
     * 修改收藏夹
     * @param updateFolderDTO
     */
    void upodateFolder(UpdateFolderDTO updateFolderDTO);

    /**
     * 删除收藏夹
     * @param folderId
     */
    void deleteFolder(Integer folderId);

    /**
     * 获取用户关注列表
     * @param userId
     * @return
     */
    List<UserFollowVO> getFollowByUserId(Integer userId);

    /**
     * 修改用户信息
     * @param userMessageDTO
     */
    void updateMessage(UserMessageDTO userMessageDTO);

    /**
     * 修改用户密码
     * @param passwordUpdateDTO
     */
    void updatePassword(PasswordUpdateDTO passwordUpdateDTO);

    /**
     * 关注用户
     * @param followDTO
     */
    void followUser(FollowDTO followDTO);

    /**
     * 取消关注
     * @param followDTO
     */
    void unfollowUser(FollowDTO followDTO);

    /**
     * 检查关注状态
     * @param followDTO
     * @return
     */
    boolean checkFollowStatus(FollowDTO followDTO);
}
