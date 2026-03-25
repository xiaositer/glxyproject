package com.glxyforum.pojo.dto;

import lombok.Data;

@Data
public class PasswordUpdateDTO {

    private Integer userId;
    private String oldPassword;
    private String newPassword;

}
