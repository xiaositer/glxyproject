package com.glxyforum.controller.front;

import com.glxyforum.pojo.dto.UserLoginDTO;
import com.glxyforum.pojo.dto.UserRegisterDTO;
import com.glxyforum.pojo.vo.UserLoginVO;
import com.glxyforum.pojo.vo.UserRegisterVO;
import com.glxyforum.result.Result;
import com.glxyforum.service.UserAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;




@RestController
@RequestMapping("/api/auth")
public class UserAuthController {

    @Autowired
    private UserAuthService userAuthService;

    @PostMapping("/login")
    public Result login(@RequestBody UserLoginDTO userLoginDTO) {

        UserLoginVO userLoginVO = userAuthService.login(userLoginDTO);

        return Result.success(userLoginVO);
    }

    @PostMapping("/register")
    public Result register(@RequestBody UserRegisterDTO userRegisterDTO) {

        UserRegisterVO userRegisterVO = userAuthService.register(userRegisterDTO);

        return Result.success(userRegisterVO);
    }

}
