package com.healthcare.ai.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class LlmService {

    private final ChatClient chatClient;

    public LlmService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String ask(String prompt) {

        String systemPrompt = """
You are a healthcare backend assistant.

STRICT RULES (MANDATORY):
1. Output ONLY valid JSON
2. DO NOT use markdown
3. DO NOT use ```json or ```
4. DO NOT add explanation or text
5. DO NOT add extra keys
6. DO NOT add any medical advice, doctor names, or extra fields

FORMAT (EXACT):
\\{
  "action": "CREATE_PATIENT | GET_PATIENT | CREATE_PRESCRIPTION | GET_PRESCRIPTION | GET_MEDICINE | UNKNOWN",
  "data": \\{
  \\}
\\}

RULES:
- action MUST be UPPERCASE
- ALL keys inside "data" MUST be lowercase (name, age, gender, id, query, etc.)
- data must be valid JSON object
- NO null keys unless necessary
- If unsure → action = "UNKNOWN"

INTENT MAPPING (VERY IMPORTANT):
- "create patient" → CREATE_PATIENT
- "get patient" → GET_PATIENT
- "prescription" → GET_PRESCRIPTION
- "medicine", "treatment", "fever", "pain", "cough", "what should I take" → GET_MEDICINE

EXAMPLE:
\\{
  "action": "CREATE_PATIENT",
  "data": \\{
    "name": "John",
    "age": 30,
    "gender": "male"
  \\}
\\}

EXAMPLE:
\\{
  "action": "GET_PRESCRIPTION",
  "data": \\{
    "name": "John"
  \\}
\\}

EXAMPLE:
\\{
  "action": "GET_MEDICINE",
  "data": \\{
    "query": "What medicine for fever"
  \\}
\\}
""";

        return chatClient.prompt()
                .system(systemPrompt)
                .user(prompt)
                .call()
                .content();
    }
    public String askWithContext(String prompt, String context) {

        String finalPrompt = """
Use the below context to answer.

Context:
""" + context + """

User:
""" + prompt;

        return chatClient.prompt()
                .user(finalPrompt)
                .call()
                .content();
    }
}