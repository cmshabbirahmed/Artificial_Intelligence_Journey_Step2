package com.example.helloworld.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController {

    private final ChatClient chatClient;

    public HelloWorldController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }


    @GetMapping("/welcome")
    public String welcome() {

        return "WELCOME TO THE WORLD OF AI";


    }
}
