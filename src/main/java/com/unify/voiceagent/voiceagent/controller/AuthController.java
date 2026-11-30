package com.unify.voiceagent.voiceagent.controller;

import com.unify.voiceagent.voiceagent.config.utils.ApiResponse;
import com.unify.voiceagent.voiceagent.entity.dto.LoginDto;
import com.unify.voiceagent.voiceagent.entity.dto.SignUpDto;
import com.unify.voiceagent.voiceagent.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<?>> login(@RequestBody LoginDto loginDto){
        return ResponseEntity.ok(authService.login(loginDto));
    }

    @PostMapping("/sign-up")
    public ResponseEntity<ApiResponse<?>> signUp(@RequestBody SignUpDto signUpDto){
        return ResponseEntity.ok(authService.signUp(signUpDto));
    }
}
