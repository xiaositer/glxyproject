package com.glxyforum.result;

import lombok.Data;

@Data
public class AIResult<T> {
    private Integer code;
    private String message;
    private T data;

    public static <T> AIResult<T> success(T data) {
        AIResult<T> result = new AIResult<>();
        result.setCode(1);
        result.setMessage("success");
        result.setData(data);
        return result;
    }
}