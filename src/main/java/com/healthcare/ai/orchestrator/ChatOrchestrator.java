package com.healthcare.ai.orchestrator;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.healthcare.ai.dto.ActionRequest;
import com.healthcare.ai.rag.service.RagService;
import com.healthcare.ai.service.LlmService;
import com.healthcare.entity.Patient;
import com.healthcare.service.PatientService;
import com.healthcare.service.PrescriptionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class ChatOrchestrator {

    private static final Logger log = LoggerFactory.getLogger(ChatOrchestrator.class);

    private final LlmService llmService;
    private final ObjectMapper objectMapper;
    private final PatientService patientService;
    private final PrescriptionService prescriptionService;
    private final RagService ragService;

    public ChatOrchestrator(LlmService llmService,
                            ObjectMapper objectMapper,
                            PatientService patientService,
                            PrescriptionService prescriptionService,
                            RagService ragService) {
        this.llmService = llmService;
        this.objectMapper = objectMapper;
        this.patientService = patientService;
        this.prescriptionService = prescriptionService;
        this.ragService = ragService;
    }

    public String process(String userInput) {
        try {
            log.info("➡️ Step 1: Sending request to LLM");
            log.info("🧾 Input: {}", userInput);

            String response = llmService.ask(userInput);
            log.info("🤖 Raw LLM Response: {}", response);

            response = cleanJson(response);
            log.info("🧹 Cleaned JSON: {}", response);

            ActionRequest request =
                    objectMapper.readValue(response, ActionRequest.class);

            log.info("🎯 Parsed Action: {}", request.getAction());
            log.info("📦 Parsed Data: {}", request.getData());

            switch (request.getAction()) {

                case "GET_PATIENT":
                    log.info("🔍 Executing GET_PATIENT");

                    String nameObj = (String) request.getData().get("name");

                    if (nameObj != null) {
                        Patient patient = patientService.getByName(nameObj);
                        String result = patient != null ? patient.toString() : "IN DB NOT FOUND";

                        log.info("📊 Patient Result: {}", result);
                        return result;
                    }

                    return "Patient lookup by name not implemented yet";


                case "CREATE_PATIENT":
                    log.info("🆕 Executing CREATE_PATIENT");

                    Map<String, Object> data = request.getData();

                    String name = (String) data.get("name");
                    Integer age = data.get("age") != null
                            ? Integer.valueOf(data.get("age").toString())
                            : null;
                    String gender = (String) data.get("gender");

                    log.info("📥 Data Extracted → name: {}, age: {}, gender: {}", name, age, gender);

                    if (name == null || age == null) {
                        log.warn("⚠️ Validation Failed: name/age missing");
                        return "Name and age are required to create patient";
                    }

                    Patient patient = new Patient();
                    patient.setName(name);
                    patient.setAge(age);
                    patient.setGender(gender);

                    Patient saved = patientService.create(patient);

                    log.info("✅ Patient Created with ID: {}", saved.getId());
                    return "Patient created with id: " + saved.getId();


                case "GET_PRESCRIPTION":
                    log.info("💊 Executing GET_PRESCRIPTION");

                    Object pIdObj = request.getData().get("id");

                    if (pIdObj != null) {
                        Long patientId = Long.valueOf(pIdObj.toString());
                        String result = prescriptionService.getByPatient(patientId).toString();

                        log.info("📊 Prescription Result: {}", result);
                        return result;
                    }

                    return "Prescription lookup by name not implemented yet";


                case "GET_MEDICINE":
                    log.info("🧠 Executing RAG Flow (GET_MEDICINE)");

                    String context = ragService.getRelevantContext(userInput);
                    log.info("📚 Retrieved Context: {}", context);

                    String finalAnswer = llmService.askWithContext(userInput, context);
                    log.info("🧾 Final RAG Answer: {}", finalAnswer);

                    return finalAnswer;


                default:
                    log.warn("❌ Unknown action received");
                    return "Unknown request";
            }

        } catch (Exception e) {
            log.error("🔥 ERROR in processing", e);
            throw new RuntimeException("Parsing failed", e);
        }
    }

    private String cleanJson(String response) {

        if (response == null) return null;

        response = response.replaceAll("```json", "")
                .replaceAll("```", "")
                .trim();

        int start = response.indexOf("{");
        int braceCount = 0;

        for (int i = start; i < response.length(); i++) {
            char c = response.charAt(i);

            if (c == '{') braceCount++;
            if (c == '}') braceCount--;

            if (braceCount == 0 && start != -1) {
                return response.substring(start, i + 1);
            }
        }

        return response;
    }
}