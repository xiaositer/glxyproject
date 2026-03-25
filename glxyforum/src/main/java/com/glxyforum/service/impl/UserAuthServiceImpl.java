package com.glxyforum.service.impl;


import com.glxyforum.mapper.UserAuthMapper;
import com.glxyforum.pojo.dto.UserLoginDTO;
import com.glxyforum.pojo.dto.UserRegisterDTO;
import com.glxyforum.pojo.entity.User;
import com.glxyforum.pojo.vo.UserLoginVO;
import com.glxyforum.pojo.vo.UserRegisterVO;
import com.glxyforum.service.UserAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserAuthServiceImpl implements UserAuthService {


    @Autowired
    private UserAuthMapper userAuthMapper;

    @Override
    public UserLoginVO login(UserLoginDTO userLoginDTO) {
        User user = userAuthMapper.selectByEmail(userLoginDTO.getEmail());

        // 1. 用户不存在
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        // 2. 账号禁用
        if (user.getStatus() != 1) {
            throw new RuntimeException("账号已禁用");
        }
        // 3. 密码不匹配
        if (!user.getPassword().equals(userLoginDTO.getPassword())) {
            throw new RuntimeException("密码错误");
        }

        // 登录成功，构建VO
        UserLoginVO userLoginVO = new UserLoginVO();
        userLoginVO.setUserId(user.getUserId());
        userLoginVO.setUsername(user.getUsername());
        userLoginVO.setEmail(user.getEmail());
        userLoginVO.setAvatarUrl(user.getAvatarUrl());
        userLoginVO.setSignature(user.getSignature());
        userLoginVO.setToken("token");
        return userLoginVO;
    }

    @Override
    public UserRegisterVO register(UserRegisterDTO userRegisterDTO) {
        // 新增：校验邮箱是否已存在
        int count = userAuthMapper.countByEmail(userRegisterDTO.getEmail());
        if (count > 0) {
//            throw new RuntimeException("该邮箱已注册"); // 开发阶段先抛异常，后续可封装为自定义异常
            return null;
        }

        User user = new User();
        user.setUsername(userRegisterDTO.getUsername());
        user.setPassword(userRegisterDTO.getPassword());
        user.setEmail(userRegisterDTO.getEmail());
        user.setAvatarUrl(null);
        user.setSignature(null);
        user.setCreateTime(LocalDateTime.now());
        user.setUpdateTime(LocalDateTime.now());
        user.setStatus(1);

        userAuthMapper.register(user); // 执行插入后，user的userId会被自动赋值（因Mapper配置了@Options）

        UserRegisterVO userRegisterVO = new UserRegisterVO();
        userRegisterVO.setUserId(user.getUserId()); // 现在能获取到自增的userId
        userRegisterVO.setUsername(user.getUsername());
        userRegisterVO.setEmail(user.getEmail());
        userRegisterVO.setAvatarUrl(user.getAvatarUrl());
        userRegisterVO.setSignature(user.getSignature());
        userRegisterVO.setToken("token");
        return userRegisterVO;
    }
}
