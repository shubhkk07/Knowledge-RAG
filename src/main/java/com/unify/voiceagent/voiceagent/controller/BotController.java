package com.unify.voiceagent.voiceagent.controller;

import com.unify.voiceagent.voiceagent.service.AIService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/bot")
@RequiredArgsConstructor
public class BotController {

    private final AIService aiService;

    @PostMapping("/query")
    public ResponseEntity<?> getResponse(@RequestBody String data){
        return ResponseEntity.ok(aiService.getResponse(data));
    }

}
