package com.glxyforum.utils;

import com.glxyforum.result.AIResult;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class AIClient {

    @Value("${ai.service.url}")
    private String aiServiceUrl;

    private final RestTemplate restTemplate;

    public AIClient() {
        this.restTemplate = new RestTemplate();
    }

    /**
     * 文本润色
     * @param text 要润色的文本
     * @param style 风格 formal/casual/academic
     * @return 润色后的文本
     */
    public String polishText(String text, String style) {
        String url = aiServiceUrl + "/ai/polish";
        
        String requestBody = String.format(
            "{\"text\": \"%s\", \"style\": \"%s\"}",
            text.replace("\"", "\\\""),
            style
        );
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);
        
        try {
            ResponseEntity<AIResult> response = restTemplate.exchange(
                url,
                HttpMethod.POST,
                entity,
                AIResult.class
            );
            
            if (response.getBody() != null && response.getBody().getCode() == 1) {
                return (String) response.getBody().getData();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return text;
    }

    /**
     * 标签推荐
     * @param title 帖子标题
     * @param content 帖子内容
     * @return 推荐的标签列表
     */
    public String[] recommendTags(String title, String content) {
        String url = aiServiceUrl + "/ai/tag-recommend";
        
        String requestBody = String.format(
            "{\"title\": \"%s\", \"content\": \"%s\"}",
            title.replace("\"", "\\\""),
            content.replace("\"", "\\\"").replace("\n", " ")
        );
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);
        
        try {
            ResponseEntity<AIResult> response = restTemplate.exchange(
                url,
                HttpMethod.POST,
                entity,
                AIResult.class
            );
            
            if (response.getBody() != null && response.getBody().getCode() == 1) {
                return (String[]) response.getBody().getData();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return new String[0];
    }
}