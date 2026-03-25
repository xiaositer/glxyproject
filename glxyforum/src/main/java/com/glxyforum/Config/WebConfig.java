package com.glxyforum.Config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Value("${avatar.upload-path}")
    private String avatarUploadPath;

    @Value("${avatar.access-path}")
    private String avatarAccessPath;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 关键一步：告诉 Spring，当访问 /avatar/** 时，去本地硬盘找文件
        // 注意：addResourceLocations 必须以 "file:" 开头
        registry.addResourceHandler(avatarAccessPath + "**")
                .addResourceLocations("file:" + avatarUploadPath);
    }
}
