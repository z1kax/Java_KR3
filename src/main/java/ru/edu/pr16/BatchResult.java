package ru.edu.pr16;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class BatchResult {
    private final AtomicInteger successCount = new AtomicInteger(0);
    private final Map<String, String> errors = new ConcurrentHashMap<>();

    public void registerSuccess() {
        successCount.incrementAndGet();
    }

    public void registerError(String documentId, String message) {
        errors.put(documentId, message);
    }

    public int getSuccessCount() {
        return successCount.get();
    }

    public Map<String, String> getErrors() {
        return errors;
    }

    public int getErrorCount() {
        return errors.size();
    }

    public int getTotalProcessed() {
        return successCount.get() + errors.size();
    }
}