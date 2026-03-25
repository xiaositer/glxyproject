package com.glxyforum.pojo.vo;


import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserGetProfileVO {

    private Integer userId;

    private String username;

    private String email;

    private String avatarUrl;

    private String signature;

    private Integer postCount;

    private Integer followCount;

    private Integer collectionCount;
}

