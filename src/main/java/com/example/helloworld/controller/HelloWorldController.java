package com.example.helloworld.controller;

import com.example.helloworld.dto.ChatRequest;
import com.example.helloworld.dto.ChatResponse;
import com.example.helloworld.service.AiChatService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class HelloWorldController {

    private final AiChatService aiChatService;

    public HelloWorldController(AiChatService aiChatService) {
        this.aiChatService = aiChatService;
    }

    @GetMapping("/welcome")
    public String welcome() {
        return "WELCOME TO THE WORLD OF AI";
    }

    @PostMapping("/ai/chat")
    public ResponseEntity<ChatResponse> chat(
            @RequestBody ChatRequest request) {

        if (request.getMessage() == null ||
                request.getMessage().isBlank()) {

            return ResponseEntity.badRequest()
                    .body(new ChatResponse(
                            "Please provide a valid question."));
        }

        if (request.getConversationId() == null ||
                request.getConversationId().isBlank()) {

            return ResponseEntity.badRequest()
                    .body(new ChatResponse(
                            "Please provide a valid conversation ID."));
        }

        String response = aiChatService.getAiResponse(
                request.getMessage(),
                request.getConversationId()
        );

        return ResponseEntity.ok(new ChatResponse(response));
    }
}