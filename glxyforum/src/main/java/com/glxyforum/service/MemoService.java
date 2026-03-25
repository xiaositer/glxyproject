package com.glxyforum.service;

import com.glxyforum.pojo.dto.MemoAddDTO;
import com.glxyforum.pojo.dto.MemoUpdateDTO;
import com.glxyforum.pojo.vo.MemoVO;

import java.util.List;

public interface MemoService {

    /**
     * 获取用户备忘录列表
     * @param userId
     * @return
     */
    List<MemoVO> getMemoList(Integer userId);

    /**
     * 添加用户备忘录
     * @param memoAddDTO
     */
    void addMemo(MemoAddDTO memoAddDTO);

    /**
     * 修改用户备忘录
     * @param memoUpdateDTO
     */
    void updateMemo(MemoUpdateDTO memoUpdateDTO);

    /**
     * 删除用户备忘录
     * @param memoId
     */
    void deleteMemo(Integer memoId);
}
