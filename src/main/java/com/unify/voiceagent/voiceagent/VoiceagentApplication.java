package com.unify.voiceagent.voiceagent;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class VoiceagentApplication {

	public static void main(String[] args) {
		SpringApplication.run(VoiceagentApplication.class, args);
	}

}

//TODO:
// 1.sign up and sign in flow with security implementation and CORS as well.
// 2.files upload in local and then saving in db and then store embeddings in vector store, should be background op.
// 3.fine tune the RAG include conversation id somehow, think for org id and userid.
// 4.think also about how to export the bot and take ip address as conservation id and if ip changes that needs to be handle as well.
// 5.give users option to configure their own vector DB and also check what the connection pool scene in vector DB as well.

