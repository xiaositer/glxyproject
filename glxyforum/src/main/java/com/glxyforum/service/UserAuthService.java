package com.glxyforum.service;

import com.glxyforum.pojo.dto.UserLoginDTO;
import com.glxyforum.pojo.dto.UserRegisterDTO;
import com.glxyforum.pojo.vo.UserLoginVO;
import com.glxyforum.pojo.vo.UserRegisterVO;

public interface UserAuthService {

    /**
     * 登录
     * @param userLoginDTO
     * @return
     */
    UserLoginVO login(UserLoginDTO userLoginDTO);

    /**
     * 注册
     * @param userRegisterDTO
     * @return
     */
    UserRegisterVO register(UserRegisterDTO userRegisterDTO);
}
