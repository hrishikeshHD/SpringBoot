package org.example.demoai.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/gemini")
public class GeminiController {

    private final ChatClient chatClient;

    public GeminiController(ChatClient.Builder chatClient) {
        this.chatClient = chatClient.build();
    }

    @GetMapping("/askMe")
    // I am temporarily commenting out your cache just to be totally safe during testing!
    // @Cacheable("gemini-cache")
    public String askMe(@RequestParam(value = "msg", defaultValue = "Tell me a fun fact about space") String msg){

        // OUR TRAP!
        System.out.println("FIRING GEMINI REQUEST NOW!");

        // Spring AI handles the request beautifully right here
        return chatClient.prompt(msg).call().content();
    }

}
