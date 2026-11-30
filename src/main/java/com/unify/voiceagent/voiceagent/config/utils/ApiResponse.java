package com.unify.voiceagent.voiceagent.config.utils;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse<T> {

    private ResponseStatus status;
    private String message;
    private T data;

    public static<T> ApiResponse<T> success(String message, T data){
        return new ApiResponse<T>(ResponseStatus.SUCCESS,message,data);
    }

    public static <T> ApiResponse<T> error(String message){
        return new ApiResponse<T>(ResponseStatus.ERROR, message, null);
    }

}

