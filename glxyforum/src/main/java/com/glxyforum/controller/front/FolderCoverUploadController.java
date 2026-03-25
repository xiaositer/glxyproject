package com.glxyforum.controller.front;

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
public class FolderCoverUploadController {

    @Value("${folder.upload-path}")
    private String folderUploadPath;

    @Value("${folder.access-path}")
    private String folderAccessPath;

    @PostMapping("/folder_cover")
    public Result uploadFolderCover(@RequestParam MultipartFile file) throws IOException {

        String originalFilename = file.getOriginalFilename();
        String suffix = originalFilename.substring(originalFilename.lastIndexOf("."));

        String fileName = UUID.randomUUID().toString() + suffix;

        File dir = new File(folderUploadPath);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        File destFile = new File(dir, fileName);
        file.transferTo(destFile);

        String folderCoverUrl = folderAccessPath + fileName;
        
        return Result.success(folderCoverUrl);
    }

}