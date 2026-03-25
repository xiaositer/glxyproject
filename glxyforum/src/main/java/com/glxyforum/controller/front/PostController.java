package com.glxyforum.controller.front;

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
import com.glxyforum.result.Result;
import com.glxyforum.service.PostService;
import org.apache.logging.log4j.util.PerformanceSensitive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    @Autowired
    private PostService postService;

    @PostMapping( "/list")
    public Result getPosts(@RequestBody PostQueryDTO postQueryDTO) {

        PageResult pageResult = postService.getPosts(postQueryDTO);
        return Result.success(pageResult);
    }

    @PostMapping("/add")
    public Result addPost(@RequestBody PostAddDTO postAddDTO) {

        postService.addPost(postAddDTO);

        return Result.success();
    }

    @GetMapping("/read")
    public Result readPost(@RequestParam Integer postId) {

        ReadPostVO readPostVO = postService.readPost(postId);

        return Result.success(readPostVO);
    }

    @GetMapping("/post_comment")
    public Result postComment(@RequestParam Integer postId) {

        List<PostCommentVO> postCommentList = postService.getCommentList(postId);

        return Result.success(postCommentList);
    }

    @PostMapping("/add_comment")
    public Result addComment(@RequestBody CommentAddDTO commentAddDTO) {

        postService.addComment(commentAddDTO);

        return Result.success();
    }

    @PostMapping("/hot_list")
    public Result getHotPosts(@RequestBody PostQueryDTO postQueryDTO) {

        PageResult pageResult = postService.getHotPosts(postQueryDTO);
        return Result.success(pageResult);
    }

    @PostMapping("/search")
    public Result searchPosts(@RequestBody PostQueryDTO postQueryDTO) {

        PageResult searchResult = postService.getPosts(postQueryDTO);
        return Result.success(searchResult);
    }

    @PostMapping("/like")
    public Result likePost(@RequestBody PostLikeDTO postLikeDTO) {

        postService.likePost(postLikeDTO);

        return Result.success();
    }

    @GetMapping("/check_like_status")
    public Result checkLikeStatus(@RequestParam Integer userId, @RequestParam Integer postId) {

        boolean status = postService.checkLikeStatus(userId, postId);

        return Result.success(status);
    }

    @PostMapping("/collect")
    public Result collectPost(@RequestBody PostCollectDTO postCollectDTO) {

        postService.collectPost(postCollectDTO);

        return Result.success();
    }

    @GetMapping("/check_collect_status")
    public Result checkCollectStatus(@RequestParam Integer userId, @RequestParam Integer postId) {

        boolean status = postService.checkCollectStatus(userId, postId);

        return Result.success(status);
    }

    @PostMapping("/update")
    public Result updatePost(@RequestBody PostUpdateDTO postUpdateDTO) {

        postService.updatePost(postUpdateDTO);

        return Result.success();
    }

    @GetMapping("/edit")
    public Result getPostForEdit(@RequestParam Integer postId) {

        PostEditVO postEditVO = postService.getPostForEdit(postId);

        return Result.success(postEditVO);
    }

    @DeleteMapping("/delete")
    public Result deletePost(@RequestParam Integer postId, @RequestParam Integer userId) {

        postService.deletePost(postId, userId);

        return Result.success();
    }

    @DeleteMapping("/delete/permanent")
    public Result permanentlyDeletePost(@RequestParam Integer postId, @RequestParam Integer userId) {

        postService.permanentlyDeletePost(postId, userId);

        return Result.success();
    }

    @PostMapping("/restore")
    public Result restorePost(@RequestParam Integer postId, @RequestParam Integer userId) {

        postService.restorePost(postId, userId);

        return Result.success();
    }


}