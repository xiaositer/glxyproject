package com.glxyforum.service.impl;

import com.glxyforum.mapper.UserProfileMapper;
import com.glxyforum.pojo.dto.*;
import com.glxyforum.pojo.entity.Folder;
import com.glxyforum.pojo.entity.User;
import com.glxyforum.pojo.vo.*;
import com.glxyforum.service.UserProfileService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserProfileServiceImpl implements UserProfileService {

    @Autowired
    private UserProfileMapper userProfileMapper;

    @Override
    public UserGetProfileVO getUserProfile(Integer userId) {

        User user = userProfileMapper.getUserProfile(userId);

        UserGetProfileVO userGetProfileVO = new UserGetProfileVO();
        userGetProfileVO.setUserId(user.getUserId());
        userGetProfileVO.setUsername(user.getUsername());
        userGetProfileVO.setEmail(user.getEmail());
        userGetProfileVO.setAvatarUrl(user.getAvatarUrl());
        userGetProfileVO.setSignature(user.getSignature());

        userGetProfileVO.setPostCount(userProfileMapper.getPostCountByUserId(userId));
        userGetProfileVO.setFollowCount(userProfileMapper.getFollowCountByUserId(userId));
        userGetProfileVO.setCollectionCount(userProfileMapper.getCollectionCountByUserId(userId));


        return userGetProfileVO;
    }

    @Override
    public List<UserProfilePostVO> getUserPostList(Integer userId) {

        List<UserProfilePostVO> userProfilePostVO = userProfileMapper.getUserPostList(userId);

        return userProfilePostVO;
    }

    @Override
    public List<UserProfilePostVO> getPublishedPosts(Integer userId) {
        List<UserProfilePostVO> publishedPosts = userProfileMapper.getPublishedPosts(userId);
        return publishedPosts;
    }

    @Override
    public List<UserProfilePostVO> getDeletedPosts(Integer userId) {
        List<UserProfilePostVO> deletedPosts = userProfileMapper.getDeletedPosts(userId);
        return deletedPosts;
    }

    @Override
    public List<UserProfilePostVO> getDraftPosts(Integer userId) {
        List<UserProfilePostVO> draftPosts = userProfileMapper.getDraftPosts(userId);
        return draftPosts;
    }

    @Override
    public List<FolderListVO> getUserFolderList(Integer userId) {

        List<FolderListVO> folderListVO = userProfileMapper.getUserFolderList(userId);


        return folderListVO;
    }

    @Override
    public List<CollectFolderListVO> getCollectFolderList(Integer userId) {
        // 1. 查询用户所有收藏夹
        List<CollectFolderListVO> folderList = userProfileMapper.getCollectFolderList(userId);

        // 2. 为每个收藏夹查询关联的帖子
        for (CollectFolderListVO folder : folderList) {
            List<PostVO> postList = userProfileMapper.getPostsByFolderId(folder.getFolderId(), userId);
            folder.setPostVOList(postList);
        }

        return folderList;
    }

    @Override
    public void addFolder(AddFolderDTO addFolderDTO) {

        Folder folder = new Folder();
        BeanUtils.copyProperties(addFolderDTO, folder);
        folder.setCreateTime(LocalDateTime.now());
        folder.setUpdateTime(LocalDateTime.now());

        userProfileMapper.addFolder(folder);
    }

    @Override
    public void upodateFolder(UpdateFolderDTO updateFolderDTO) {

        Folder folder = new Folder();
        BeanUtils.copyProperties(updateFolderDTO, folder);
        folder.setUpdateTime(LocalDateTime.now());
        userProfileMapper.updateFolder(folder);

    }

    @Override
    public void deleteFolder(Integer folderId) {

        userProfileMapper.deleteFolder(folderId);

    }

    @Override
    public List<UserFollowVO> getFollowByUserId(Integer userId) {

        List<UserFollowVO> followListVO = userProfileMapper.getFollowByUserId(userId);

        return followListVO;
    }

    @Override
    public void updateMessage(UserMessageDTO userMessageDTO) {

        userProfileMapper.updateMessage(userMessageDTO);

    }

    @Override
    public void updatePassword(PasswordUpdateDTO passwordUpdateDTO) {

        // 1. 非空参数校验
        if (passwordUpdateDTO.getUserId() == null
                || passwordUpdateDTO.getOldPassword() == null
                || passwordUpdateDTO.getNewPassword() == null) {
            throw new IllegalArgumentException("用户ID、旧密码、新密码不能为空");
        }

        // 2. 查询数据库中存储的旧密码
        String dbPassword = userProfileMapper.getPasswordByUserId(passwordUpdateDTO.getUserId());
        if (dbPassword == null) {
            throw new RuntimeException("用户不存在或账号已被禁用");
        }

        // 3. 明文比对旧密码（无加密）
        if (!dbPassword.equals(passwordUpdateDTO.getOldPassword())) {
            throw new RuntimeException("旧密码错误");
        }

        userProfileMapper.updatePassword(passwordUpdateDTO.getUserId(), passwordUpdateDTO.getNewPassword());

    }

    @Override
    public void followUser(FollowDTO followDTO) {
        if (followDTO.getUserId().equals(followDTO.getFollowUserId())) {
            throw new RuntimeException("不能关注自己");
        }
        Integer count = userProfileMapper.checkFollowStatus(followDTO.getUserId(), followDTO.getFollowUserId());
        if (count > 0) {
            throw new RuntimeException("已经关注了该用户");
        }
        userProfileMapper.addFollow(followDTO.getUserId(), followDTO.getFollowUserId());
    }

    @Override
    public void unfollowUser(FollowDTO followDTO) {
        userProfileMapper.deleteFollow(followDTO.getUserId(), followDTO.getFollowUserId());
    }

    @Override
    public boolean checkFollowStatus(FollowDTO followDTO) {
        Integer count = userProfileMapper.checkFollowStatus(followDTO.getUserId(), followDTO.getFollowUserId());
        return count > 0;
    }
}
