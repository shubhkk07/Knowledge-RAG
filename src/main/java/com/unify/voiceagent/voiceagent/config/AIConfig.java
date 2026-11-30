package com.unify.voiceagent.voiceagent.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AIConfig {

    @Bean
    public ChatClient openAiClient(ChatModel chatModel){
        return ChatClient.create(chatModel);
    }

}
