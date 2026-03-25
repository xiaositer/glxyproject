package com.glxyforum.pojo.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Memo {

    private Integer memoId;

    private String content;

    private Integer userId;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    private Integer Status;

    private Integer isFinished;

}
