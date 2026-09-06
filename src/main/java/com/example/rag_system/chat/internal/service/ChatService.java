package com.example.rag_system.chat.internal.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import com.example.rag_system.chat.api.ChatRequestDto;
import com.example.rag_system.chat.internal.LegalPromptTemplate;

import reactor.core.publisher.Flux;

@Service
public class ChatService {
    private final ChatClient chatClient;

    public ChatService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public Flux<String> chat(ChatRequestDto chatRequestDto) {
        return chatClient.prompt()
                .system(LegalPromptTemplate.SYSTEM_PROMPT)
                .user(chatRequestDto.message())
                .stream()
                .content();
    }
}
