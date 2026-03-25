package com.glxyforum.pojo.dto;

import lombok.Data;

@Data
public class MemoUpdateDTO {
    private Integer memoId;
    private String content;
    private Integer isFinished;
}
