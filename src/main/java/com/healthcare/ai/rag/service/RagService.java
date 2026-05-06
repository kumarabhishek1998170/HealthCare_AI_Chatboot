package com.healthcare.ai.rag.service;

import com.healthcare.ai.rag.embedding.EmbeddingService;
import com.healthcare.ai.rag.store.InMemoryVectorStore;
import com.healthcare.entity.Prescription;
import com.healthcare.service.PrescriptionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RagService {

    private static final Logger log = LoggerFactory.getLogger(RagService.class);

    private final EmbeddingService embeddingService;
    private final PrescriptionService prescriptionService;
    private final InMemoryVectorStore store = new InMemoryVectorStore();

    public RagService(EmbeddingService embeddingService,
                      PrescriptionService prescriptionService) {
        this.embeddingService = embeddingService;
        this.prescriptionService = prescriptionService;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void init() {
        log.info("🚀 [RAG INIT] Application ready → Loading vector data...");
        loadData();
    }

    // load data into vector store
    public void loadData() {
        log.info("📥 [RAG LOAD] Fetching prescriptions from DB");

        List<Prescription> list = prescriptionService.getAll();

        if (list == null || list.isEmpty()) {
            log.warn("⚠️ No prescriptions found in DB. Vector store will be empty.");
            return;
        }

        log.info("📊 Total prescriptions fetched: {}", list.size());

        for (Prescription p : list) {
            String text = "For symptom: " + p.getDoctorNotes() +
                    ", use treatment: " + p.getMedicines();

            log.info("🧾 Preparing text for embedding (id={}): {}", p.getId(), text);

            List<Double> vector = embeddingService.embed(text);

            log.info("🧠 Embedding generated (size={}): [vector hidden]", vector.size());

            store.save(p.getId().toString(), vector, text);

            log.info("💾 Stored in vector DB with id={}", p.getId());
        }

        log.info("✅ [RAG LOAD COMPLETE] Vector store size: {}", store.getVectors().size());
    }

    public String getRelevantContext(String query) {

        log.info("🔎 [RAG SEARCH] Incoming query: {}", query);

        List<Double> queryVector = embeddingService.embed(query);

        log.info("🧠 Query embedding generated (size={}): [vector hidden]", queryVector.size());

        String bestMatch = store.findTopMatch(queryVector);

        if (bestMatch == null) {
            log.warn("⚠️ No relevant context found");
            return "NO_CONTEXT_FOUND";
        }

        log.info("🏆 Best match found: {}", bestMatch);

        return bestMatch;
    }
}