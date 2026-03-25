package com.glxyforum.pojo.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Folder {

    private Integer folderId;

    private Integer userId;

    private String folderName;

    private String avatarUrl;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    private Integer isDeleted;
}
