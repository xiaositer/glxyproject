package com.glxyforum.pojo.dto;

import lombok.Data;

@Data
public class PostQueryDTO {
    private Integer page;         // 页码
    private Integer pageSize;     // 每页数量
    private Integer sectionId;    // 板块ID
    private Integer tagId;        // 标签ID
    private String search;        // 搜索关键词
    private String sort;          // 排序方式：newest-最新发布 hot-最热讨论

}
