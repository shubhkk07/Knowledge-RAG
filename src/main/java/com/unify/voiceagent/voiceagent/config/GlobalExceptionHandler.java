package com.unify.voiceagent.voiceagent.config;

import com.unify.voiceagent.voiceagent.config.utils.ApiResponse;
import io.jsonwebtoken.JwtException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ApiResponse<?>> wrongCredentials(BadCredentialsException ex){
        return new ResponseEntity<>(ApiResponse.error("Wrong Credentials"), HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(JwtException.class)
    public ResponseEntity<ApiResponse<?>> JWOExpired(JwtException ex){
        return new ResponseEntity<>(ApiResponse.error("JWT token expired"), HttpStatus.UNAUTHORIZED);
    }
}
