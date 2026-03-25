package com.glxyforum.controller.front;

import com.glxyforum.pojo.vo.AvatarUploadVO;
import com.glxyforum.result.Result;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@RestController
@RequestMapping("/api/upload")
public class AvatarUploadController {

    @Value("${avatar.upload-path}")
    private String avatarUploadPath;

    @Value("${avatar.access-path}")
    private String avatarAccessPath;

    @PostMapping("/avatar")
    public Result uploadAvatar(@RequestParam MultipartFile file) throws IOException {

        String originalFilename = file.getOriginalFilename();
        String suffix = originalFilename.substring(originalFilename.lastIndexOf("."));

        String fileName = UUID.randomUUID().toString() + suffix;

        File dir = new File(avatarUploadPath);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        File destFile = new File(dir, fileName);
        file.transferTo(destFile);

        // 5. 组装头像访问路径并返回
        String avatarUrl = avatarAccessPath + fileName;
        AvatarUploadVO avatarUploadVO = new AvatarUploadVO();
        avatarUploadVO.setAvatarUrl(avatarUrl);
        return Result.success(avatarUploadVO);
    }

}
