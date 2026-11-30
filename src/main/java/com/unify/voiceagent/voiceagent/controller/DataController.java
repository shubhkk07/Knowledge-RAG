package com.unify.voiceagent.voiceagent.controller;

import com.openai.core.MultipartField;
import com.unify.voiceagent.voiceagent.config.EmitterRegistry;
import com.unify.voiceagent.voiceagent.config.utils.ApiResponse;
import com.unify.voiceagent.voiceagent.service.EmbeddingService;
import lombok.RequiredArgsConstructor;
import okhttp3.MultipartBody;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.List;

@RestController
@RequestMapping("/data")
@RequiredArgsConstructor
public class DataController {

    private final EmbeddingService embeddingService;
    private final EmitterRegistry emitterRegistry;

    @PostMapping(value = "/upload-files",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> uploadData(@RequestParam("files") List<MultipartFile> files){
        String result = embeddingService.uploadFilesInVectorDb(files);
        return ResponseEntity.ok(ApiResponse.success("Upload File Started successfully",result));
    }

    @GetMapping("/job/{jobId}")
    public SseEmitter getProgress(@PathVariable String jobId){
        SseEmitter emitter = new SseEmitter(30 * 60 * 1000L);
        emitterRegistry.add(jobId,emitter);
        emitter.onCompletion(()-> emitterRegistry.remove(jobId));
        emitter.onError((e)->{
            System.out.println("error: "+e);
            emitterRegistry.remove(jobId);
        });
        emitter.onTimeout(()-> emitterRegistry.remove(jobId));
        return emitter;
    }

}
