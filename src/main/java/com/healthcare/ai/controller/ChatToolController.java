package com.healthcare.ai.controller;

import com.healthcare.ai.service.ToolLlmService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/chat-v2")
public class ChatToolController {

//    private final ToolLlmService service;
//
//    public ChatToolController(ToolLlmService service) {
//        this.service = service;
//    }
//
//    @GetMapping
//    public String chat(@RequestParam String message) {
//        return service.chat(message);
//    }
}
