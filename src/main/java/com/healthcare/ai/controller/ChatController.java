package com.healthcare.ai.controller;

import com.healthcare.ai.orchestrator.ChatOrchestrator;
import com.healthcare.ai.service.LlmService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chat")
public class ChatController {

    private static final Logger log = LoggerFactory.getLogger(ChatController.class);

    private final ChatOrchestrator orchestrator;
    private final LlmService llmService;

    public ChatController(ChatOrchestrator orchestrator, LlmService llmService) {
        this.orchestrator = orchestrator;
        this.llmService = llmService;
    }

    @GetMapping
    public String chat(@RequestParam String message) {

        log.info("========================================");
        log.info("🚀 CHAT REQUEST START");
        log.info("📥 User Input: {}", message);

        long startTime = System.currentTimeMillis();

        String response = orchestrator.process(message);

        long endTime = System.currentTimeMillis();

        log.info("📤 Final Response: {}", response);
        log.info("⏱️ Total Time Taken: {} ms", (endTime - startTime));
        log.info("✅ CHAT REQUEST END");
        log.info("========================================");

        return response;
    }
}