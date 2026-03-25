package com.glxyforum.pojo.vo;

import lombok.Data;

@Data
public class FolderListVO {

    private Long folderId;

    private String folderName;

    private String avatarUrl;

    private String createTime;

    private Integer collectCount;
}
