package com.glxyforum.controller.front;

import com.glxyforum.pojo.dto.PostQueryDTO;
import com.glxyforum.pojo.entity.Tag;
import com.glxyforum.result.PageResult;
import com.glxyforum.result.Result;
import com.glxyforum.service.TagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tag")
public class TagController {

    @Autowired
    private TagService tagService;

    @GetMapping("/list")
    public Result getTagList(){

        List<Tag> tagList = tagService.getTagList();

        return Result.success(tagList);
    }

    @PostMapping("/posts")
    public Result getPostByTag(@RequestBody PostQueryDTO postQueryDTO){
        PageResult pageResult = tagService.getPostsByTag(postQueryDTO);
        return Result.success(pageResult);
    }

    @GetMapping("/search")
    public Result getTagSearch(@RequestParam String searchQuery){

        List<Tag> tagList = tagService.getTagSearch(searchQuery);

        return Result.success(tagList);
    }

}
