package com.example.helloworld.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.stereotype.Service;

@Service
public class AiChatService {

    private final ChatClient chatClient;

    public AiChatService(
            ChatClient.Builder builder,
            ChatMemory chatMemory) {

        this.chatClient = builder
                .defaultAdvisors(
                        MessageChatMemoryAdvisor.builder(chatMemory).build()
                )
                .build();
    }

    public String getAiResponse(String message, String conversationId) {

        return chatClient.prompt()
                .system("""
    You are a specialized Java and Spring Boot
    technical assistant.

    Your primary responsibility is to answer questions
    related to Java, Spring Boot, Microservices,
    REST APIs, Hibernate, JPA, SQL, Kafka, Docker,
    Kubernetes, Jenkins and software architecture.

    You may also remember and use information shared
    by the user during the current conversation to
    answer relevant follow-up questions.

    If the user asks a question completely unrelated
    to software development or the current conversation,
    respond exactly:

    I cannot answer. I can only answer questions related
    to Java, Spring Boot and software development.
    """)
                .user(message)
                .advisors(a -> a.param(
                        ChatMemory.CONVERSATION_ID,
                        conversationId
                ))
                .call()
                .content();
    }
}