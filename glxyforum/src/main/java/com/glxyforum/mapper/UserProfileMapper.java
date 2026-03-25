package com.glxyforum.mapper;

import com.glxyforum.pojo.dto.AddFolderDTO;
import com.glxyforum.pojo.dto.UserMessageDTO;
import com.glxyforum.pojo.entity.Folder;
import com.glxyforum.pojo.entity.User;
import com.glxyforum.pojo.vo.*;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserProfileMapper {

    @Select("select * from user where user_id = #{userId}")
    User getUserProfile(Integer userId);

    @Select("select count(*) from post where user_id = #{userId}")
    Integer getPostCountByUserId(Integer userId);

    @Select("select count(*) from collection where user_id = #{userId}")
    Integer getCollectionCountByUserId(Integer userId);

    @Select("select count(*) from follow where user_id = #{userId}")
    Integer getFollowCountByUserId(Integer userId);

    @Select("select * from post where user_id = #{userId} order by create_time desc")
    List<UserProfilePostVO> getUserPostList(Integer userId);

    /**
     * 获取用户已发布的帖子
     * @param userId
     * @return
     */
    @Select("select * from post where user_id = #{userId} and post_status = 1 and delete_status = 0 order by create_time desc")
    List<UserProfilePostVO> getPublishedPosts(Integer userId);

    /**
     * 获取用户已删除的帖子
     * @param userId
     * @return
     */
    @Select("select * from post where user_id = #{userId} and delete_status = 1 order by create_time desc")
    List<UserProfilePostVO> getDeletedPosts(Integer userId);

    /**
     * 获取用户草稿箱的帖子
     * @param userId
     * @return
     */
    @Select("select * from post where user_id = #{userId} and post_status = 0 and delete_status = 0 order by create_time desc")
    List<UserProfilePostVO> getDraftPosts(Integer userId);

    List<FolderListVO> getUserFolderList(Integer userId);

    List<CollectFolderListVO> getCollectFolderList(Integer userId);

    List<PostVO> getPostsByFolderId(@Param("folderId") Long folderId, @Param("userId") Integer userId);

    @Insert("insert into user_folder (user_id, folder_name, avatar_url, create_time, update_time) values (#{userId}, #{folderName}, #{avatarUrl}, #{createTime}, #{updateTime})")
    void addFolder(Folder folder);

    @Update("update user_folder set folder_name = #{folderName}, avatar_url = #{avatarUrl}, update_time = #{updateTime} where folder_id = #{folderId}")
    void updateFolder(Folder folder);

    @Update("update user_folder set is_deleted = 1,update_time = now() where folder_id = #{folderId}")
    void deleteFolder(Integer folderId);

    List<UserFollowVO> getFollowByUserId(Integer userId);

    @Update("update user set username = #{userName},avatar_url = #{avatarUrl},signature = #{signature},update_time = now() where user_id = #{userId}")
    void updateMessage(UserMessageDTO userMessageDTO);

    @Select("select password from user where user_id = #{userId}")
    String getPasswordByUserId(Integer userId);

    @Update("update user set password = #{newPassword} where user_id = #{userId}")
    void updatePassword(Integer userId, String newPassword);

    @Insert("insert into follow (user_id, follow_user_id, create_time) values (#{userId}, #{followUserId}, NOW())")
    void addFollow(@Param("userId") Integer userId, @Param("followUserId") Integer followUserId);

    @Delete("delete from follow where user_id = #{userId} and follow_user_id = #{followUserId}")
    void deleteFollow(@Param("userId") Integer userId, @Param("followUserId") Integer followUserId);

    @Select("select count(*) from follow where user_id = #{userId} and follow_user_id = #{followUserId}")
    Integer checkFollowStatus(@Param("userId") Integer userId, @Param("followUserId") Integer followUserId);
}
