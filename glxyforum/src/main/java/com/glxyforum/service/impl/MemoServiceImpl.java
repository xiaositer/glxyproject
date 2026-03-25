package com.glxyforum.service.impl;

import com.glxyforum.mapper.MemoMapper;
import com.glxyforum.pojo.dto.MemoAddDTO;
import com.glxyforum.pojo.dto.MemoUpdateDTO;
import com.glxyforum.pojo.entity.Memo;
import com.glxyforum.pojo.vo.MemoVO;
import com.glxyforum.service.MemoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MemoServiceImpl implements MemoService {

    @Autowired
    private MemoMapper memoMapper;

    @Override
    public List<MemoVO> getMemoList(Integer userId) {

        List<MemoVO> memoList = memoMapper.getMemoList(userId);

        return memoList;
    }

    @Override
    public void addMemo(MemoAddDTO memoAddDTO) {

        Memo memo = new Memo();
        memo.setContent(memoAddDTO.getContent());
        memo.setUserId(memoAddDTO.getUserId());
        memo.setCreateTime(LocalDateTime.now());
        memo.setUpdateTime(LocalDateTime.now());
        memo.setStatus(1);

        memoMapper.addMemo(memo);
    }

    @Override
    public void updateMemo(MemoUpdateDTO memoUpdateDTO) {

        Memo memo = new Memo();
        memo.setMemoId(memoUpdateDTO.getMemoId());
        memo.setContent(memoUpdateDTO.getContent());
        memo.setUpdateTime(LocalDateTime.now());
        memo.setIsFinished(memoUpdateDTO.getIsFinished());
        memoMapper.updateMemo(memo);

    }

    @Override
    public void deleteMemo(Integer memoId) {

        memoMapper.deleteMemo(memoId);

    }
}
