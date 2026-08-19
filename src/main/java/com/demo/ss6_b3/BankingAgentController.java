package com.demo.ss6_b3;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/agent")
public class BankingAgentController {

    private final ChatClient chatClient;

    public BankingAgentController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder
                .defaultTools("bankTransferTool")
                .build();
    }

    @PostMapping("/chat")
    public Map<String, Object> chat(@RequestParam String prompt) {
        String responseMessage = chatClient.prompt()
                .user(prompt)
                .call()
                .content();

        return Map.of(
                "status", "SUCCESS",
                "prompt", prompt,
                "response", responseMessage
        );
    }
}
