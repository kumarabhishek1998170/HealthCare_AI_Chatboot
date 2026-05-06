package com.healthcare.ai.rag.store;

import java.util.*;

public class InMemoryVectorStore {

    private final Map<String, List<Double>> store = new HashMap<>();
    private final Map<String, String> metadata = new HashMap<>();

    public void save(String id, List<Double> vector, String data) {
        store.put(id, vector);
        metadata.put(id, data);
    }

    public Map<String, String> getAll() {
        return metadata;
    }

    public Map<String, List<Double>> getVectors() {
        return store;
    }

    public String findTopMatch(List<Double> queryVector) {

        double maxScore = -1;
        String bestMatch = null;

        for (String id : store.keySet()) {
            List<Double> vector = store.get(id);

            double score = cosineSimilarity(queryVector, vector);

            if (score > maxScore) {
                maxScore = score;
                bestMatch = metadata.get(id);
            }
        }
        System.out.println( "BEST MATCH - >> " + bestMatch);

        return bestMatch;
    }

    private double cosineSimilarity(List<Double> v1, List<Double> v2) {
        double dot = 0.0;
        double norm1 = 0.0;
        double norm2 = 0.0;

        for (int i = 0; i < v1.size(); i++) {
            dot += v1.get(i) * v2.get(i);
            norm1 += Math.pow(v1.get(i), 2);
            norm2 += Math.pow(v2.get(i), 2);
        }

        return dot / (Math.sqrt(norm1) * Math.sqrt(norm2));
    }
}