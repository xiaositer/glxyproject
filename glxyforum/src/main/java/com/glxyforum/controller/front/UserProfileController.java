package com.glxyforum.controller.front;

import com.glxyforum.pojo.dto.AddFolderDTO;
import com.glxyforum.pojo.dto.PasswordUpdateDTO;
import com.glxyforum.pojo.dto.UpdateFolderDTO;
import com.glxyforum.pojo.dto.UserMessageDTO;
import com.glxyforum.pojo.dto.FollowDTO;
import com.glxyforum.pojo.vo.*;
import com.glxyforum.result.Result;
import com.glxyforum.service.UserProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserProfileController {

    @Autowired
    private UserProfileService userProfileService;


    @GetMapping("/profile")
    public Result profile(@RequestParam Integer userId) {

        UserGetProfileVO userGetProfileVO = userProfileService.getUserProfile(userId);

        return Result.success(userGetProfileVO);
    }

    @GetMapping("/post")
    public Result post(@RequestParam Integer userId) {

        List<UserProfilePostVO> userProfilePostVO = userProfileService.getUserPostList(userId);

        return Result.success(userProfilePostVO);
    }

    @GetMapping("/post/published")
    public Result publishedPosts(@RequestParam Integer userId) {

        List<UserProfilePostVO> publishedPosts = userProfileService.getPublishedPosts(userId);

        return Result.success(publishedPosts);
    }

    @GetMapping("/post/deleted")
    public Result deletedPosts(@RequestParam Integer userId) {

        List<UserProfilePostVO> deletedPosts = userProfileService.getDeletedPosts(userId);

        return Result.success(deletedPosts);
    }

    @GetMapping("/post/draft")
    public Result draftPosts(@RequestParam Integer userId) {

        List<UserProfilePostVO> draftPosts = userProfileService.getDraftPosts(userId);

        return Result.success(draftPosts);
    }

    @GetMapping("/folder")
    public Result folder(@RequestParam Integer userId) {

        List<FolderListVO> folderListVO = userProfileService.getUserFolderList(userId);

        return Result.success(folderListVO);
    }

    @GetMapping("/collect_folder")
    public Result collectFolder(@RequestParam Integer userId) {

        List<CollectFolderListVO> collectFolderListVO = userProfileService.getCollectFolderList(userId);

        return Result.success(collectFolderListVO);
    }

    @PostMapping("/add_folder")
    public Result addFolder(@RequestBody AddFolderDTO addFolderDTO) {

        userProfileService.addFolder(addFolderDTO);

        return Result.success();
    }

    @PostMapping("/update_folder")
    public Result updateFolder(@RequestBody UpdateFolderDTO updateFolderDTO) {

        userProfileService.upodateFolder(updateFolderDTO);

        return Result.success();
    }

    @DeleteMapping("/delete_folder")
    public Result deleteFolder(@RequestParam Integer folderId) {

        userProfileService.deleteFolder(folderId);

        return Result.success();
    }

    @GetMapping("/follow")
    public Result follow(@RequestParam Integer userId) {

       List<UserFollowVO> followListVO = userProfileService.getFollowByUserId(userId);

        return Result.success(followListVO);
    }

    @PostMapping("/update_message")
    public Result messageUpdate(@RequestBody UserMessageDTO userMessageDTO) {

        userProfileService.updateMessage(userMessageDTO);

        return Result.success();
    }

    @PostMapping("/update_password")
    public Result updatePassword(@RequestBody PasswordUpdateDTO passwordUpdateDTO) {

        userProfileService.updatePassword(passwordUpdateDTO);

        return Result.success();
    }

    @PostMapping("/follow")
    public Result follow(@RequestBody FollowDTO followDTO) {

        userProfileService.followUser(followDTO);

        return Result.success();
    }

    @DeleteMapping("/follow")
    public Result unfollow(@RequestBody FollowDTO followDTO) {

        userProfileService.unfollowUser(followDTO);

        return Result.success();
    }

    @GetMapping("/follow/status")
    public Result checkFollowStatus(@RequestParam Integer userId, @RequestParam Integer followUserId) {
        FollowDTO followDTO = new FollowDTO();
        followDTO.setUserId(userId);
        followDTO.setFollowUserId(followUserId);

        boolean status = userProfileService.checkFollowStatus(followDTO);

        return Result.success(status);
    }

}
