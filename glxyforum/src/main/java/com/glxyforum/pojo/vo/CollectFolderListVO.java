package com.glxyforum.pojo.vo;

import lombok.Data;

import java.util.List;

@Data
public class CollectFolderListVO {

    private Long folderId;

    private String folderName;

    private String avatarUrl;

    private String createTime;

    private Integer collectCount;

    private List<PostVO> postVOList;
}
