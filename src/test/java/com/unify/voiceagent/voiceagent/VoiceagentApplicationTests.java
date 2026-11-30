package com.unify.voiceagent.voiceagent;

import com.unify.voiceagent.voiceagent.service.EmbeddingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class VoiceagentApplicationTests {

    @Autowired
    EmbeddingService embeddingService;

	@Test
	void contextLoads() {
	}

    @Test
    void embeddingTest(){
        var result = embeddingService.getEmbeddings("This is a big text");
        for(float r: result){
            System.out.println(r+ " ");
        }
    }

    @Test
    void ingestData(){
        embeddingService.ingestData("This is to be store in vector db");
    }

}
