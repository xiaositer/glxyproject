package com.glxyforum.mapper;

import com.glxyforum.pojo.dto.MemoAddDTO;
import com.glxyforum.pojo.entity.Memo;
import com.glxyforum.pojo.vo.MemoVO;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface MemoMapper {

    /**
     * 获取用户备忘录列表
     * @param userId
     * @return
     */
    @Select("select memo_id,content,is_finished from memo where user_id = #{userId} and status = 1 order by create_time")
    List<MemoVO> getMemoList(Integer userId);

    /**
     * 添加备忘录
     * @param memo
     */
    void addMemo(Memo memo);

    /**
     * 修改备忘录
     * @param memo
     */
    void updateMemo(Memo memo);

    /**
     * 删除备忘录
     * @param memoId
     */
    @Update("update memo set status = 0 where memo_id = #{memoId}")
    void deleteMemo(Integer memoId);
}
