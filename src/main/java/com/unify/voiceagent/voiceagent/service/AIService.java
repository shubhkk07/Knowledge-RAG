package com.unify.voiceagent.voiceagent.service;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.document.Document;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AIService {

    private final ChatClient chatClient;
    private final EmbeddingService embeddingService;

    public Object getResponse(String prompt){
        String template = """
                You are a AI chatbot for the organization.
                Rules:
                Answer the question using only the provided context.
                If the answer cannot be found in the context, state: "I don't have enough information to answer.               
                Do not assume, extrapolate, or use outside knowledge.
                Keep answers clear, accurate, and concise.
                Context:
                {context}
                
                Answer in a friendly tone, conversational tone
                """;
        PromptTemplate pt = new PromptTemplate(template);

        List<Document> docs = embeddingService.findRelevantDocuments(prompt);
        String context = docs.stream().map(Document::getText).collect(Collectors.joining("\n\n"));
        String systemPrompt = pt.render(Map.of("context",context));

        return chatClient.prompt()
                .system(systemPrompt)
                .user(prompt)
                .call()
                .content();
    }
}
