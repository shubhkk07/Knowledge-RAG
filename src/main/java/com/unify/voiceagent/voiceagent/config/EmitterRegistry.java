package com.unify.voiceagent.voiceagent.config;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class EmitterRegistry {

    private final ConcurrentHashMap<String,SseEmitter> map = new ConcurrentHashMap<>();

    public SseEmitter getEmitter(String jobId){
        return map.get(jobId);
    }

    public void add(String jobId, SseEmitter emitter){
        map.put(jobId, emitter);
    }

    public void remove(String jobId){
        map.remove(jobId);
    }

    public void sendProgressToClient(String jobId, String name, Object data) throws IOException {
        SseEmitter emitter = getEmitter(jobId);
        if(emitter != null){
            emitter.send(SseEmitter.event().name(name).data(data));
        }
    }

    public void closeEmitter(String jobId){
        SseEmitter emitter = getEmitter(jobId);
        if(emitter != null){
            emitter.complete();
        }
    }

}
