package com.glxyforum.controller.front;

import com.glxyforum.pojo.dto.AIPolishDTO;
import com.glxyforum.result.Result;
import com.glxyforum.utils.AIClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
public class AIController {

    @Autowired
    private AIClient aiClient;

    @PostMapping("/polish")
    public Result polish(@RequestBody AIPolishDTO aiPolishDTO) {
        String polishedText = aiClient.polishText(
            aiPolishDTO.getText(),
            aiPolishDTO.getStyle()
        );
        return Result.success(polishedText);
    }

}