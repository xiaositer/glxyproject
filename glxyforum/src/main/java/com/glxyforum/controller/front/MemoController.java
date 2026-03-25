package com.glxyforum.controller.front;

import com.glxyforum.pojo.dto.MemoAddDTO;
import com.glxyforum.pojo.dto.MemoUpdateDTO;
import com.glxyforum.pojo.vo.MemoVO;
import com.glxyforum.result.Result;
import com.glxyforum.service.MemoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/memo")
public class MemoController {

    @Autowired
    private MemoService memoService;

    @GetMapping("/list")
    public Result getMemoList(@RequestParam Integer userId) {

        List<MemoVO> memoList = memoService.getMemoList(userId);

        return Result.success(memoList);
    }

    @PostMapping("/add")
    public Result addMemo(@RequestBody MemoAddDTO memoAddDTO) {

        memoService.addMemo(memoAddDTO);

        return Result.success();
    }

    @DeleteMapping("/delete")
    public Result deleteMemo(@RequestParam Integer memoId) {

        memoService.deleteMemo(memoId);

        return Result.success();
    }

    @PostMapping("/update")
    public Result updateMemo(@RequestBody MemoUpdateDTO memoUpdateDTO) {

        memoService.updateMemo(memoUpdateDTO);

        return Result.success();
    }

}
