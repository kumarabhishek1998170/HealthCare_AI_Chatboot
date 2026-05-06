package com.healthcare.ai.service;


import com.healthcare.controller.PatientTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ToolLlmService {

//    private final ChatClient chatClient;
//
//    public ToolLlmService(ChatClient.Builder builder,
//                          PatientTools patientTools, ChatClient chatClient) {
//
////        this.chatClient = builder
////                .defaultTools(patientTools) // 👈 IMPORTANT
////                .build();
//        this.chatClient = chatClient;
//    }
//
//    public String chat(String prompt) {
//
//        return chatClient.prompt()
//                .user(prompt)
//                .call()
//                .content();
//    }
}