package ru.edu.pr16;

public class ProcessingResult {
    private final String documentId;
    private final boolean success;
    private final String message;

    public ProcessingResult(String documentId, boolean success, String message) {
        this.documentId = documentId;
        this.success = success;
        this.message = message;
    }
    public String getDocumentId() { return documentId; }
    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }

    public static ProcessingResult ok(String id) {
        return new ProcessingResult(id, true, "OK");
    }
    public static ProcessingResult error(String id, String msg) {
        return new ProcessingResult(id, false, msg);
    }
}